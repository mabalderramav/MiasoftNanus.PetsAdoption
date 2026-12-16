# AGENTS.md

Instructions for AI coding agents (Claude Code, Copilot, Codex, etc.) working on **MiasoftNanus.PetsAdoption.Backend**. Read [README.md](README.md) for the project overview.

## Project snapshot

- Java 25, Gradle 9.9.4 multi-module build (always use `./gradlew`, never a system Gradle).
- Architecture: **Clean Architecture + Hexagonal Architecture (Ports & Adapters) + Domain-Driven Design**.
- Modules: `domain`, `application`, `infrastructure`, `boot`.
- Common deps (Log4j2, Lombok, JUnit 6, AssertJ) come from the root `build.gradle` — don't redeclare them in module builds.
- Stage: the `domain` model (`pet`, `petType`, `user`, `adoption`) is implemented and unit-tested; `application`, `infrastructure` and `boot` still only contain `.gitkeep` placeholders.
- Requirements: [.agents/docs/FinalProjectGuidelines.md](.agents/docs/FinalProjectGuidelines.md) is the source of truth for the REST endpoints, data model (Pet, PetType, User, Adoption), class diagram and database schema.
- Database: **PostgreSQL** (planned; the driver and Spring Data JPA are not added yet).

## Commands

```bash
./gradlew build              # compile + test everything
./gradlew test               # all tests
./gradlew :<module>:test     # one module, e.g. :domain:test
./gradlew :<module>:compileJava
```

Run the relevant build/tests before declaring a task done.

## How the three approaches fit together

| Module | Clean Architecture | Hexagonal | DDD |
|---|---|---|---|
| `domain` | Entities (enterprise rules) | Core | Aggregates, entities, value objects, domain exceptions |
| `application` | Use cases (application rules) | Core + ports (`port/in`, `port/out`) | Application services, commands, repository interfaces |
| `infrastructure` | Interface adapters | Driving & driven adapters | Repository implementations, model mappers |
| `boot` | Frameworks & drivers | Composition root (wires adapters to ports) | — |

### The Dependency Rule (non-negotiable)

```
boot ──► infrastructure ──► application ──► domain
```

- Source code dependencies only point **inward**. An inner module must never import from an outer one.
- `domain` and `application` must not import Spring, JPA (`jakarta.persistence`), Jackson, servlet, or any other framework type. Lombok and Log4j2 are the only allowed libraries there.
- Data crosses boundaries as plain objects (commands, records, domain types) — never as JPA entities or HTTP DTOs.
- Module dependencies are already declared in each `build.gradle` and must stay this way:

  | Module | `build.gradle` dependencies |
  |---|---|
  | `domain` | none — never add a project dependency here |
  | `application` | `project(":domain")` |
  | `infrastructure` | `project(":domain")`, `project(":application")` |
  | `boot` | `project(":domain")`, `project(":application")`, `project(":infrastructure")` |

- Never add an outward dependency (e.g. `domain` → `application`, `application` → `infrastructure`); if code seems to need one, introduce a port instead.
- `implementation` is not transitive: if a module uses another module's classes directly, declare that module explicitly.
- Framework dependencies (Spring, JPA, …) go only in `infrastructure/build.gradle` or `boot/build.gradle`.

## Layer rules

### `domain` — DDD model (Clean: Entities)

Shared building blocks live in `domain.abstraction`:

| Class | Purpose |
|---|---|
| `Entity` | Base class of every aggregate root/entity. Holds the `long id` and defines `equals`/`hashCode` **once**: two entities are equal when they have the same concrete class and the same id. |
| `DomainException` | Root of every domain exception (`extends RuntimeException`). |

One package per aggregate: `pet`, `petType`, `adoption`, `user`. Every aggregate has `entity` and `exception`; only `user` has a `valueObject` package today. Create the other packages when they are first needed:

| Package | Put here |
|---|---|
| `entity` | Aggregate root + internal entities. Have identity and **behavior** (methods that enforce invariants), not just getters/setters. |
| `valueObject` | Immutable value objects, implemented as `record`s, validated in the constructor (e.g. `Email`, `Phone`). |
| `enums` | Enumerations of the aggregate (e.g. adoption status). Never name it `enum` (reserved keyword). |
| `error` | Error codes/descriptors for the aggregate. |
| `exception` | Domain exceptions thrown when a rule/invariant is violated. |

Current model (see `FinalProjectGuidelines.md` for the fields):

| Aggregate | Factory | Rules |
|---|---|---|
| `Pet` | `Pet.create(id, name, age, available, petTypeId)` | `id >= 0`; name not blank, ≤ `Pet.NAME_MAX_LENGTH` (100); `0 <= age <= 20`; `petTypeId >= 0` |
| `PetType` | `PetType.create(id, name)` | `id >= 0`; name not blank, ≤ `PetType.NAME_MAX_LENGTH` (100) |
| `User` | `User.create(id, name, Email, Phone)` | `id >= 0`; name not blank, ≤ `User.NAME_MAX_LENGTH` (100); email and phone not null |
| `Email` | `new Email(value)` | not null, ≤ `Email.MAX_LENGTH` (255), local part and domain without leading/trailing/consecutive dots, TLD of ≥ 2 letters |
| `Phone` | `new Phone(value)` | not null, optional `+` followed by 10–15 digits |
| `Adoption` | `Adoption.create(id, petId, userId, LocalDateTime adoptionDate, Clock clock)` | ids `>= 0`; date not null and **not in the future** (`<= LocalDateTime.now(clock)`); `clock` not null (`NullPointerException`) |

Implementation rules for aggregates:
- Extend `Entity`; annotate with `@Getter` and `@ToString(callSuper = true)` only. **Never** `@Data`, `@Setter` or `@EqualsAndHashCode` (equality is defined in `Entity`).
- Fields are `private final`; the constructor is private; a static `create(...)` factory runs every validation before calling it.
- String limits mirror the DDL columns and are exposed as `public static final` constants (`NAME_MAX_LENGTH`, `MAX_LENGTH`).
- **IDs are plain `long` for now** (no `PetId`/`UserId` value objects yet); references to other aggregates are `long xxxId` fields. Introducing ID value objects is a future refactor.
- Never call `now()` without a clock: time-dependent rules receive a `java.time.Clock` (a JDK type, allowed in the domain), supplied by the application layer.

#### Exceptions

- Each aggregate has one `<Aggregate>DomainException extends DomainException` that wraps the message: `"<Aggregate> domain exception occurred related to: [<detail>]"` (e.g. `"Pet type domain exception occurred related to: [...]"`).
- Specific exceptions extend their aggregate exception and are named `<Aggregate><Field><Rule>Exception`: `PetIdCannotBeNegativeException`, `PetNameCannotBeNullOrBlankException`, `PetNameTooLongException`, `UserEmailCannotBeNullException`, `AdoptionDateCannotBeInFutureException`…
- `<Aggregate>ReferenceIdCannotBeNegativeException` lives in the **referenced** aggregate and is thrown by aggregates holding that reference (e.g. `Adoption` throws `PetReferenceIdCannotBeNegativeException`).
- Detail messages follow `"<Aggregate> <field> [<value>] <rule>."` (e.g. `"Pet id [-1] cannot be negative."`). "Too long" messages report the length, not the value.

DDD rules:
- **Rich model, not anemic.** Business rules live in aggregates/value objects (e.g. `adoption.approve()`), not in services.
- **Aggregate root is the only entry point.** Outside code never modifies internal entities directly.
- **Reference other aggregates by ID only** (`Adoption` holds `long petId` and `long userId`, not `Pet` or `User`).
- **One aggregate per transaction**; cross-aggregate coordination happens in the application layer.
- **Always-valid objects**: constructors/factories reject invalid state; avoid public no-arg constructors and public setters.
- Use the **ubiquitous language**: class and method names come from the adoption business (Pet, Adopter, AdoptionRequest, approve, reject…), not from technical terms.
- Logic that doesn't belong to a single aggregate goes in a domain service inside `domain` (create a `service` package in the aggregate when needed).

### `application` — Use cases (Clean) + Ports (Hexagonal)

| Package | Put here |
|---|---|
| `port/in` | Inbound (driving) ports: one interface per use case, e.g. `RegisterPetUseCase`, `RequestAdoptionUseCase`. |
| `port/out` | Outbound (driven) ports: repository and gateway interfaces, e.g. `PetRepositoryPort`, `NotificationPort`. Expressed in domain types. |
| `command` | Immutable input objects for use cases (`record`s), e.g. `RegisterPetCommand`. |
| `service` | Use case implementations (`implements XxxUseCase`). Orchestrate: load aggregate via outbound port → call domain behavior → save via outbound port. |

- Services hold no business rules themselves — they delegate to the domain.
- Services depend on **port interfaces**, never on adapters.
- Transaction boundaries belong to the use case.

### `infrastructure` — Adapters (Clean: Interface Adapters)

| Package | Put here |
|---|---|
| `in/rest` | Driving adapters: controllers, request/response DTOs, DTO ↔ command/domain mappers. Controllers call **inbound ports** only. |
| `in/security` | Authentication/authorization adapters. |
| `out/jpa` | Driven adapters: JPA entities, Spring Data repositories, and classes that **implement outbound ports**, mapping JPA entity ↔ domain aggregate. Target database is PostgreSQL; table/column names, types and identity keys follow the schema in `FinalProjectGuidelines.md` (e.g. `users`, never `user`, which is reserved in PostgreSQL). |

- JPA entities and HTTP DTOs never leave this module.
- Translate technical exceptions into domain/application exceptions (or HTTP errors) at the adapter.

### `boot` — Composition root (Clean: Frameworks & Drivers)

- Entry point (`Main`) and configuration that wires adapters to ports (bean definitions, properties).
- No business logic.

## Adding a feature (checklist)

1. Read [FinalProjectGuidelines.md](.agents/docs/FinalProjectGuidelines.md) and the spec in `.agents/features/` if one exists.
2. **domain**: model/extend the aggregate, value objects, exceptions; unit-test them.
3. **application**: add the inbound port, command, outbound port(s) and service; unit-test with fake ports.
4. **infrastructure**: add the REST adapter and persistence adapter implementing the outbound port; integration-test them.
5. **boot**: wire any new beans/configuration.
6. Run `./gradlew build`.

## Conventions

- Base package: `MiasoftNanus.PetsAdoption.Backend.<module>.<...>`. Keep the existing spelling `infraestructure` unless the user asks to rename it.
- Naming: `XxxUseCase` (inbound port), `XxxService` (use case impl), `XxxCommand`, `XxxRepositoryPort` / `XxxPort` (outbound port), `XxxController`, `XxxJpaEntity`, `XxxJpaAdapter`, `XxxMapper`.
- Remove the `.gitkeep` from a package once you add a real class to it.
- Prefer `record`s for value objects, commands and DTOs; use Lombok sparingly in the domain (never `@Data` / `@Setter` on aggregates).
- Logging: Log4j2 only (`@Log4j2` or `LogManager.getLogger(...)`). No `System.out` in production code.
- Tests: JUnit Jupiter + **AssertJ** (`assertThat`, `assertThatThrownBy`) in `<module>/src/test/java`, mirroring the main package.
  - Domain tests use real objects only: **no Mockito**, no frameworks.
  - Arrange-Act-Assert, separated by blank lines.
  - One test class per production class (`PetTest`, `EmailTest`…); exceptions are grouped per aggregate (`PetExceptionsTest`).
  - Method names: `method_should_expected_when_condition` (e.g. `create_should_throwPetRangeAge_when_ageIsOutOfRange`).
  - Use `@ParameterizedTest` for boundaries, assert exception type **and** full message, and test time-dependent code with `Clock.fixed(...)`.
- Keep changes scoped to the request; don't add frameworks (e.g. Spring Boot) or dependencies without being asked.

## Known gotchas

- **`enum` is a reserved Java keyword.** The old empty `enum` packages were removed; when an aggregate needs enumerations, create an `enums` package, never `enum`.
- `application/port/iout` looks like a typo of `port/out` (this document uses `port/out`); confirm with the user before relying on or renaming it.
- `boot/Main.java` is the IntelliJ template placeholder; `boot` has no `application` plugin yet, so `./gradlew :boot:run` won't work.
- Each module's `log4j2.xml` writes to `logs/<module>.log`; `logs/` is not in `.gitignore` yet and must not be committed.

## Agent resources (`.agents/`)

- `.agents/skills/` – installed skills (pinned in `skills-lock.json`):
  - `java-springboot`, `dr-jskill` – Spring Boot guidance (apply only in `infrastructure` / `boot`)
  - `java-junit`, `java-testing` – testing
  - `java-code-review` – reviews (also check the Dependency Rule)
  - `java-docs` – Javadoc/documentation
  - `add-cucumber-tests`, `cucumber-best-practices` – Cucumber/BDD acceptance tests
- `.agents/docs/` – project documentation for agents (design notes, architecture decisions, ubiquitous-language glossary).
  - `FinalProjectGuidelines.md` – project requirements: endpoints, entities, class diagram, PostgreSQL database diagram and reference DDL.
- `.agents/features/` – feature specs; read the relevant spec before implementing, and add one for new features when asked.

## Git

- Commit only when asked. Use short, imperative messages (matches existing history, e.g. `add log4j dependency and setup it`).
- Never commit `build/`, `.gradle/`, `.idea/`, `logs/` or secrets.
