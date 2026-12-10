# Spring Framework Core and IoC Container — Examples and Labs

The chapter labs should be completed in order:

1. Build a notification service with constructor injection and two implementations.
2. Use @Configuration and @Bean, then replace them with component scanning and compare.
3. Demonstrate singleton versus prototype scope and observe injected prototype behaviour.
4. Add a profile-specific DataSource configuration.
5. Publish a domain event and test a listener.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
