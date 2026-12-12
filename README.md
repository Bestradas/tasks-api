# Project name

> One line explaining what it is and what it's for.

![CI](https://github.com/YOUR_USER/YOUR_REPO/actions/workflows/ci.yml/badge.svg)

## What it is

Describe the problem it solves and the scope (2 to 4 lines).

## Stack

- Java 25 (LTS)
- Spring Boot
- PostgreSQL
- Maven (wrapper included)
- Docker / Docker Compose
- GitHub Actions

## How to run it

### Requirements

- Java 25 (recommended via SDKMAN: `sdk env install`)
- Docker (Colima or OrbStack)

### Local

```bash
docker compose up -d db        # starts Postgres only
./mvnw spring-boot:run         # starts the app
```

### Everything in containers

```bash
docker compose up --build
```

### Tests

```bash
./mvnw verify
```

## Structure

```
src/main/java      # application code
src/test/java      # tests
.github/           # CI, Dependabot and PR template
```

## Architecture decisions

Record here the reasoning behind important decisions. This is what carries the most value in an interview.

| Decision | Alternatives | Why |
|---|---|---|
| Example: Postgres | MongoDB, MySQL | Relational data and pgvector support down the road |

## What I learned

Short notes per milestone (useful for LinkedIn and interviews).

## Roadmap

- [ ] First endpoint
- [ ] Persistence
- [ ] Integration tests with Testcontainers
- [ ] Deployment
