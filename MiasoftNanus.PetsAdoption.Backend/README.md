# MiasoftNanus.PetsAdoption.Backend

Backend for the **MiasoftNanus Pets Adoption** platform: a service for publishing pets, classifying them by type, and managing adoption requests between users.

> **Status:** the domain model (`pet`, `petType`, `user`, `adoption`) is implemented and unit-tested. The application, infrastructure and boot modules are still placeholders.

## Requirements

The full requirements, including the class diagram, the database diagram and a reference PostgreSQL DDL, are in [.agents/docs/FinalProjectGuidelines.md](.agents/docs/FinalProjectGuidelines.md).

| Operation | Method | Path |
|---|---|---|
| Register a pet | `POST` | `/api/pets` |
| Retrieve pets available for adoption | `GET` | `/api/pets` |
| Update pet information | `PUT` | `/api/pets/{id}` |
| Delete a pet | `DELETE` | `/api/pets/{id}` |
| Register a user | `POST` | `/api/users` |
| Adopt a pet | `POST` | `/api/adoptions` |

## Tech stack

| Area | Choice |
|---|---|
| Language | Java 25 (Gradle toolchain) |
| Build | Gradle 9.9.4 (wrapper included), multi-module |
| Logging | Log4j2 2.26.1 (`log4j2.xml` per module) |
| Boilerplate | Lombok 1.18.48 |
| Tests | JUnit 6 (Jupiter, via `junit-bom` 6.1.3) + AssertJ 3.27.7 |
| Database | PostgreSQL (planned, not wired yet) |

Shared dependencies are declared once in the root `build.gradle` (`allprojects { plugins.withId('java') { ... } }`), so every module gets logging, Lombok, JUnit and AssertJ automatically.

## Architecture

The backend combines three complementary approaches:

| Approach | What it gives us |
|---|---|
| **Clean Architecture** | Concentric layers with the **Dependency Rule**: source code dependencies only point inward. Business rules know nothing about frameworks, databases or the web. |
| **Hexagonal Architecture (Ports & Adapters)** | The application core talks to the outside world only through **ports** (interfaces). **Adapters** implement them: driving adapters (REST, security) call inbound ports, driven adapters (JPA) implement outbound ports. |
| **Domain-Driven Design (DDD)** | The domain is modeled with a **ubiquitous language**, split into **aggregates** made of entities and value objects, protecting their own invariants. |

### Layers and modules

```
┌──────────────────────────────────────────────────────────┐
│ boot              Frameworks & Drivers (composition root) │
│ ┌──────────────────────────────────────────────────────┐ │
│ │ infrastructure  Interface Adapters (Hexagonal adapters)│ │
│ │ ┌──────────────────────────────────────────────────┐ │ │
│ │ │ application   Use Cases + Ports (in / out)       │ │ │
│ │ │ ┌──────────────────────────────────────────────┐ │ │ │
│ │ │ │ domain      Entities, Value Objects (DDD)    │ │ │ │
│ │ │ └──────────────────────────────────────────────┘ │ │ │
│ │ └──────────────────────────────────────────────────┘ │ │
│ └──────────────────────────────────────────────────────┘ │
└──────────────────────────────────────────────────────────┘

Dependency Rule:  boot ──► infrastructure ──► application ──► domain
```

### Module dependencies (Gradle)

These dependencies are already declared in each module's `build.gradle` and enforce the Dependency Rule at compile time:

| Module | Depends on |
|---|---|
| `domain` | — (no project dependencies) |
| `application` | `domain` |
| `infrastructure` | `domain`, `application` |
| `boot` | `domain`, `application`, `infrastructure` |

```
boot ───────────► infrastructure ───────────► application ───────────► domain
  │                     │                          ▲                     ▲
  │                     └──────────────────────────┼─────────────────────┤
  └────────────────────────────────────────────────┴─────────────────────┘
```

Dependencies use `implementation`, which is **not transitive**: a module must declare every module whose classes it uses directly.

| Module | Clean Architecture layer | Hexagonal role | DDD building blocks |
|---|---|---|---|
| `domain` | Enterprise business rules (Entities) | Core of the hexagon | Aggregates, entities, value objects, enums, domain errors & exceptions |
| `application` | Application business rules (Use Cases) | Core + **ports** (`port/in`, `port/out`) | Application services orchestrating aggregates, commands, repository interfaces (as outbound ports) |
| `infrastructure` | Interface Adapters | **Adapters**: driving (`in/rest`, `in/security`) and driven (`out/jpa`) | Repository implementations, mapping between persistence/API models and the domain |
| `boot` | Frameworks & Drivers | Wires adapters to ports | — |

### Request flow

```
HTTP request
  → in/rest Controller                (driving adapter)
  → port/in UseCase interface         (inbound port)
  → service implementation            (use case)
      → domain aggregates             (business rules & invariants)
      → port/out Repository interface (outbound port)
  → out/jpa Repository adapter        (driven adapter)
  → PostgreSQL
```

### Domain model (DDD)

Each aggregate lives in its own package under `domain/.../domain/`:

| Aggregate | Meaning |
|---|---|
| `pet` | A pet published for adoption |
| `petType` | Pet category (dog, cat, …) |
| `adoption` | An adoption request/process linking a user and a pet |
| `user` | Adopters and publishers |

Shared building blocks live in `abstraction`:

| Class | Contents |
|---|---|
| `Entity` | Base class of every aggregate; holds the `long id`. Entities are equal when they have the same type and the same id. |
| `DomainException` | Root of every domain exception (unchecked) |

Every aggregate has an `entity` and an `exception` package; the others are created when first needed (today only `user` has a `valueObject` package):

| Package | Contents |
|---|---|
| `entity` | Aggregate root and internal entities (identity + behavior) |
| `valueObject` | Immutable value objects (e.g. `Email`, `Phone`) |
| `enums` | Enumerations (e.g. adoption status) — not yet created |
| `error` | Error codes/descriptors for the aggregate — not yet created |
| `exception` | Domain exceptions thrown when invariants are violated |

Aggregates are created through a static `create(...)` factory that validates every field (e.g. names are mandatory and at most 100 characters, a pet's age is 0–20, a user needs a valid `Email` and `Phone`, and an adoption date cannot be in the future). `Adoption.create(...)` receives a `java.time.Clock`, so "now" is supplied by the caller and is testable.

Exceptions form a hierarchy: `DomainException` → `<Aggregate>DomainException` (e.g. `PetDomainException`) → specific exception (e.g. `PetIdCannotBeNegativeException`, `PetNameTooLongException`).

Aggregates reference each other **by ID only**. IDs are currently plain `long` values (e.g. `Adoption` holds `long petId` and `long userId`, not `Pet` / `User` objects); dedicated ID value objects may be introduced later. Fields of each entity are defined in [FinalProjectGuidelines.md](.agents/docs/FinalProjectGuidelines.md#data-model-entities).

### Package root

```
MiasoftNanus.PetsAdoption.Backend.<module>
```

e.g. `MiasoftNanus.PetsAdoption.Backend.domain.pet.entity`. The infrastructure package is currently spelled `infraestructure`.

## Project structure

```
.
├── build.gradle                 # shared config: Java toolchain + common dependencies
├── settings.gradle              # modules: application, domain, infrastructure, boot
├── gradle.properties            # daemon JVM args (needed for Java 24+)
├── domain/
│   ├── src/main/java/.../domain/abstraction/            # Entity, DomainException
│   ├── src/main/java/.../domain/{pet,petType,adoption}/{entity,exception}
│   ├── src/main/java/.../domain/user/{entity,exception,valueObject}
│   └── src/test/java/.../domain/...                     # unit tests, same packages
├── application/
│   └── .../application/{port/in,port/iout,command,service}
├── infrastructure/
│   └── .../infraestructure/{in/rest,in/security,out/jpa}
├── boot/
│   └── .../boot/Main.java
└── .agents/                     # AI agent skills, docs and feature specs (see AGENTS.md)
    └── docs/FinalProjectGuidelines.md   # project requirements, diagrams, PostgreSQL schema
```

## Getting started

### Prerequisites

- JDK 25 (or let Gradle provision it through the toolchain)
- No local Gradle install needed — use the wrapper

### Build & test

```bash
./gradlew build          # compile + test all modules
./gradlew test           # run tests only
./gradlew :domain:test   # test a single module
./gradlew clean
```

### Run

`boot` currently contains a placeholder `Main`. Run it from your IDE, or add the `application` plugin to `boot/build.gradle` to enable `./gradlew :boot:run`.

## Testing strategy

| Layer | Test type |
|---|---|
| `domain` | Pure unit tests of aggregates, value objects and exceptions with JUnit + AssertJ — no mocks (no Mockito), no frameworks; time is fixed with `Clock.fixed(...)` |
| `application` | Unit tests of use cases with fake/mocked outbound ports |
| `infrastructure` | Integration tests of adapters (REST, persistence) |
| `boot` | End-to-end / smoke tests of the wired application |

## Logging

Each module ships its own `src/main/resources/log4j2.xml` writing to the console and to `logs/<module>.log`. Use the Log4j2 API (or Lombok's `@Log4j2`):

```java
@Log4j2
public class Example {
    void run() { log.info("Hello"); }
}
```

## Roadmap

- [x] Wire module dependencies (`project(':domain')`, etc.) in each `build.gradle`
- [ ] Resolve package naming issues (`port/iout` vs `port/out`; aggregates use `enums`, never `enum`, when enumerations are added)
- [x] Model the `pet`, `petType`, `user` and `adoption` aggregates (first version, with unit tests)
- [ ] Define inbound/outbound ports and use-case services
- [ ] Add Spring Boot to `infrastructure` / `boot`
- [ ] REST, persistence (JPA) and security adapters
- [ ] Add the PostgreSQL driver and create the schema (see the reference DDL)
- [ ] Implement the six endpoints from the Final Project Guidelines

## AI agents

Guidelines for AI coding agents working in this repo are in [AGENTS.md](AGENTS.md).
