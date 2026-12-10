# Spring Boot — Examples and Labs

The chapter labs should be completed in order:

1. Build the starter Order Service in /labs/order-service.
2. Create type-safe @ConfigurationProperties and validate required settings.
3. Add a custom Actuator health indicator.
4. Compare local and production profile settings without committing secrets.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
