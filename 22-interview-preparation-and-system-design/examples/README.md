# Spring Interview Preparation and System Design — Examples and Labs

The chapter labs should be completed in order:

1. Deliver a 10-minute Order Service architecture walkthrough.
2. Debug seeded failures in dependency injection, transactions, JPA, security, and messaging.
3. Design a resilient order workflow with outbox, saga, retries, and observability.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
