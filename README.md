# Mastering Spring Boot (Second Edition): Companion Code

Code for the book *Mastering Spring Boot, Second Edition: Updated for Spring Boot 4.2*, by Aneesh Kumar.

Everything here is built with **Spring Boot 4.2.0**, Spring Framework 7.1, Spring Security 7.2, Spring Cloud 2026.0.0 and **Java 21** (Java 17 is the minimum for Spring Boot 4).

## Prerequisites

- JDK 21 or later (`java -version`)
- Nothing else for building: each module has a Maven wrapper (`./mvnw`, or `mvnw.cmd` on Windows)
- Docker, only for the parts that need it: Docker Compose in Chapters 8 and 21, and the Testcontainers test in Chapter 19

## Chapters and modules

| Chapters | Folder | What it is |
|---|---|---|
| 2-8, 11-20, 26 | `ch02-to-20-student-api` | The running Student Management API |
| 9-10 | `ch09-10-security` | Spring Security: Basic, JWT resource server, Actuator rules (profiles `basic`, `jwt`, `actuator`) |
| 21 | `ch21-messaging` | Kafka and RabbitMQ |
| 22-23 | `ch22-23-cloud` | Eureka, Config Server, Gateway, load balancing, circuit breaker (five applications) |
| 24 | `ch24-graphql` | Spring for GraphQL |
| 25 | `ch25-grpc` | Built-in gRPC |
| 27 | `ch27-observability` | Micrometer, OpenTelemetry, Prometheus |

## Running a module

```bash
cd ch02-to-20-student-api
./mvnw test              # run the tests
./mvnw spring-boot:run   # start the application on http://localhost:8080
```

### Per-module notes

- **ch02-to-20-student-api**: starts with the in-memory H2 database. Use `--spring.profiles.active=postgres` or `mysql` with Docker Compose (see `compose.yaml`, and copy `.env.example` to `.env` if you want to change the settings). The test `StudentRepositoryPostgresTest` is skipped when Docker is not available.
- **ch09-10-security**: pick a profile, for example `./mvnw spring-boot:run -Dspring-boot.run.profiles=basic`. The `jwt` profile expects an OpenID provider such as Keycloak at the issuer URI in `application-jwt.properties`. The tests do not need one.
- **ch21-messaging**: needs Kafka and RabbitMQ. `spring-boot-docker-compose` starts them from `compose.yaml` when you run the application. Send events with the `/events/kafka` and `/events/rabbit` endpoints (see Chapter 21).
- **ch22-23-cloud**: start in this order: `config-server` (8888), `discovery-server` (8761), `student-service` (8082), `enrollment-service` (8083), `api-gateway` (8080). Each folder is its own Maven project, so run `./mvnw spring-boot:run` inside each one.
- **ch24-graphql**: GraphiQL is at http://localhost:8080/graphiql
- **ch25-grpc**: the gRPC server listens on port 9090.
- **ch27-observability**: traces go to an OTLP endpoint (`management.opentelemetry.tracing.export.otlp.endpoint`). Start any OTLP-capable collector, or ignore the export errors.

## What has been tested

Automated tests pass for the student API, security, GraphQL, gRPC and observability modules, and each application in `ch22-23-cloud` has a test that proves it starts. **Not run:** anything that needs Docker (Docker Compose, Testcontainers, the container image), the messaging module against real brokers, a real Keycloak server and the five cloud applications running together. See Appendix B of the book for details.

## Secrets

There are no secrets in this repository. The `.env.example` files hold only local development defaults. Do not commit a real `.env` file.

## License

MIT. See `LICENSE`.
