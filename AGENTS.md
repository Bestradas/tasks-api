# AGENTS.md

Context for AI agents (Antigravity, Copilot, Gemini CLI, Claude, etc.).
Keep this file short and up to date: it's the first thing the agent reads.

## Project

- **What it is:** (one line)
- **Stack:** Java 25, Spring Boot, Maven, Lombok, PostgreSQL, Docker
- **Repo goal:** learning and portfolio. Prioritize clear, well-explained code over "clever" solutions.

## Commands

```bash
./mvnw spring-boot:run     # run the app
./mvnw verify              # compile, tests and checks
./mvnw test                # unit tests only
docker compose up -d db    # start local Postgres
docker compose up --build  # everything in containers
```

## Conventions

- Package by feature, not by technical layer.
- Thin controllers; business logic goes in services.
- DTOs as `record`; never expose JPA entities in the API.
- Constructor injection (via `@RequiredArgsConstructor`); no field-level `@Autowired`.
- Validation with Jakarta Validation (`@Valid`).
- Database migrations with Flyway; do not use `ddl-auto=update`.
- Tests: JUnit 5 + AssertJ; integration tests with Testcontainers.
- Commits in Conventional Commits format (`feat:`, `fix:`, `docs:`, `test:`, `chore:`).

## Lombok

- Allowed: `@Getter`, `@RequiredArgsConstructor`, `@Slf4j`.
- Never use `@Data` on JPA entities: its generated `equals`, `hashCode` and `toString`
  clash with lazy relations and Hibernate proxies. On entities use `@Getter` and,
  only where needed, targeted `@Setter`.
- DTOs stay as `record`; Lombok is not needed there.
- `@Builder` only where a constructor would be genuinely awkward.
- Do not use `@SneakyThrows`, `@Cleanup` or `val`/`var` from Lombok.
- Lombok settings live in `lombok.config`; do not change it without asking.

## Rules for the agent

- Before big changes, propose a plan and wait for confirmation.
- Briefly explain the why behind what you do: I'm learning.
- Don't add dependencies without justifying them.
- Every behavior change must come with its test.
- Never include secrets or keys in code; use environment variables.
- Small, reviewable changes: one topic per PR.

## Do NOT touch without asking

- `.github/workflows/`
- `lombok.config`
- Migrations that have already been applied
- `pom.xml`: Spring Boot and Java versions
