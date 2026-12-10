# Spring Cloud and Distributed Systems — Examples and Labs

The chapter labs should be completed in order:

1. Build two services registered with a discovery server.
2. Add a gateway with route predicates and a rate limiter.
3. Introduce a circuit breaker with timeout and fallback tests.
4. Publish an event through Spring Cloud Stream and verify consumer-group behaviour.
5. Write a Spring Cloud Contract for a service boundary.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
