# Spring Modulith and Modular Monolith Architecture — Examples and Labs

The chapter labs should be completed in order:

1. Split the Order Service into order, inventory, payment, and notification modules.
2. Add module verification tests to CI.
3. Publish an OrderPlaced event and test module-level integration.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
