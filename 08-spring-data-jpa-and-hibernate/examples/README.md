# Spring Data JPA and Hibernate — Examples and Labs

The chapter labs should be completed in order:

1. Extend Order Service with OrderLine and Customer relationships.
2. Reproduce and fix N+1 with fetch joins or entity graphs.
3. Add optimistic locking and test concurrent updates.
4. Implement a Specification-based filter with pagination.
5. Add Flyway migrations and disable automatic schema mutation in production profile.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
