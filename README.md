# MiasoftNanus.PetsAdoption

**MiasoftNanus Pets Adoption** is a full-stack platform for publishing pets, classifying them by type, and managing adoption requests between users.

The repository is a monorepo with two applications:

| Project | Description | Status |
|---|---|---|
| [`MiasoftNanus.PetsAdoption.Backend`](MiasoftNanus.PetsAdoption.Backend/README.md) | REST API and business logic (Java 25, Gradle multi-module) | 🚧 In progress: initialization |
| `MiasoftNanus.PetsAdoption.Frontend` | Web client that consumes the backend API | ⏳ Planned |

> **Current stage:** work starts with the **backend**. The frontend will be added once the backend's core domain and API are in place.

## Repository structure

```
.
├── MiasoftNanus.PetsAdoption.Backend/    # Backend (Java 25 + Gradle)
│   ├── domain/                           # Entities, value objects (DDD)
│   ├── application/                      # Use cases + ports
│   ├── infrastructure/                   # Adapters (REST, security, JPA)
│   ├── boot/                             # Composition root / entry point
│   ├── README.md                         # Backend documentation
│   └── AGENTS.md                         # Guidelines for AI coding agents
├── MiasoftNanus.PetsAdoption.Frontend/   # Frontend (planned)
├── LICENSE
└── README.md
```

## Architecture overview

```
┌──────────────────────┐   HTTP / JSON   ┌───────────────────────────────┐        ┌──────────┐
│  PetsAdoption        │ ──────────────► │  PetsAdoption                 │ ─────► │ Database │
│  Frontend (planned)  │ ◄────────────── │  Backend (REST API)           │ ◄───── │          │
└──────────────────────┘                 └───────────────────────────────┘        └──────────┘
```

## Backend

The backend follows **Clean Architecture**, **Hexagonal Architecture (Ports & Adapters)** and **Domain-Driven Design**, split into the Gradle modules `domain`, `application`, `infrastructure` and `boot`.

| Area | Choice |
|---|---|
| Language | Java 25 (Gradle toolchain) |
| Build | Gradle 9.9.3 (wrapper included), multi-module |
| Logging | Log4j2 |
| Boilerplate | Lombok |
| Tests | JUnit 6 (Jupiter) |

Quick start:

```bash
cd MiasoftNanus.PetsAdoption.Backend
./gradlew build
```

See the [backend README](MiasoftNanus.PetsAdoption.Backend/README.md) for the full architecture, module layout and development guide.

## Frontend

Planned. Its stack and setup will be documented here when work on it begins.

## Roadmap

- [x] Backend: multi-module Gradle setup and module dependencies
- [ ] Backend: model the `pet`, `petType`, `user` and `adoption` aggregates
- [ ] Backend: use cases, ports, and REST / persistence / security adapters
- [ ] Frontend: choose the stack and scaffold `MiasoftNanus.PetsAdoption.Frontend`
- [ ] Frontend: integrate with the backend API

## License

Distributed under the Apache License 2.0. See [LICENSE](LICENSE).
