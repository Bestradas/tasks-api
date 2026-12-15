# tasks-api

> A task management REST API built with modern Java and Spring Boot, used as a hands-on project to practice clean code, testing and professional engineering workflows.

![CI](https://github.com/YOUR_USER/tasks-api/actions/workflows/ci.yml/badge.svg)

**Status:** work in progress. The project foundation (build, CI, containers, test infrastructure) is done; core features are under development. See the [roadmap](#roadmap).

## What it is

A backend service to create, organize and track tasks. The domain is deliberately simple: the goal of this repo is to demonstrate engineering practices (clean architecture, automated tests against a real database, versioned schema migrations, CI and containerized deployment) rather than complex business logic.

## Stack

| Area | Choice |
|---|---|
| Language | Java 25 (LTS) |
| Framework | Spring Boot 4.2 |
| Build | Maven (wrapper included) |
| Database | PostgreSQL |
| Migrations | Flyway |
| Persistence | Spring Data JPA |
| Testing | JUnit 5, AssertJ, Testcontainers |
| Boilerplate | Lombok (used selectively) |
| Operations | Spring Boot Actuator |
| Containers | Docker, Docker Compose |
| CI | GitHub Actions, Dependabot |

## Getting started

### Requirements

- Java 25 (recommended via SDKMAN: `sdk env install`)
- Docker (Colima or OrbStack on macOS)

### Run the tests

Tests run against a real, disposable PostgreSQL started by Testcontainers, so Docker must be running.

```bash
./mvnw verify
```

### Run locally

```bash
docker compose up -d db        # starts PostgreSQL only
./mvnw spring-boot:run         # starts the application
```

### Run everything in containers

```bash
docker compose up --build
```

## Project structure

```
src/main/java            application code, packaged by feature
src/main/resources       configuration and Flyway migrations (db/migration)
src/test/java            unit and integration tests
.github/                 CI workflow, Dependabot and PR template
Dockerfile               multi-stage build (JDK to build, JRE to run)
docker-compose.yml       local PostgreSQL and full-stack setup
AGENTS.md                conventions for AI coding agents
```

## Engineering practices

- **Pull requests only:** `main` is protected; every change goes through a PR and must pass CI.
- **Conventional Commits** for a readable history (`feat:`, `fix:`, `docs:`, `chore:`).
- **Tests run against real infrastructure:** integration tests use Testcontainers, not in-memory substitutes.
- **Schema as code:** all database changes are versioned Flyway migrations.
- **Automated dependency updates** with Dependabot.

## Architecture decisions

| Decision | Alternatives considered | Why |
|---|---|---|
| PostgreSQL | MongoDB, MySQL | Relational data fits the domain; leaves the door open to pgvector later |
| Flyway migrations | Hibernate `ddl-auto`, Liquibase | Reviewable, reproducible and versioned schema changes; plain SQL keeps it simple |
| Testcontainers | H2 in-memory | Tests run on the same engine as production, avoiding dialect differences |
| Package by feature | Package by layer | Keeps related code together and makes boundaries clearer as the project grows |
| DTOs as `record`, entities never exposed | Returning JPA entities | Decouples the API contract from the persistence model |
| Lombok, selectively | No Lombok | Removes boilerplate; `@Data` is avoided on JPA entities because of `equals`/`hashCode` pitfalls |
| Manual `docker compose` for local dev | Spring Boot Docker Compose support | Makes the datasource configuration explicit and easier to reason about |

## What I learned

Short notes per milestone.

**2026-12-11: project foundation**
- Testcontainers starts a disposable PostgreSQL for tests, so tests use the same database engine as production.
- Flyway versions the database schema; applied migrations are never edited, fixes go in a new migration.
- Branch rulesets are not inherited from a template repository, so each project needs its own.

## Roadmap

- [x] Project bootstrap (Spring Boot, Maven, Lombok)
- [x] CI with GitHub Actions
- [x] Dockerfile and Docker Compose
- [x] Integration test infrastructure with Testcontainers
- [ ] `Task` entity and first Flyway migration
- [ ] CRUD REST endpoints with validation
- [ ] Consistent error handling (RFC 9457 problem details)
- [ ] Pagination and filtering
- [ ] API documentation (OpenAPI)
- [ ] Basic authentication and authorization with Spring Security
- [ ] Health checks and metrics with Actuator
- [ ] Deployment to a cloud environment
