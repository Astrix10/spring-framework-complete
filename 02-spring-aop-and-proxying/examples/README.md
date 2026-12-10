# Spring AOP and Proxy-Based Infrastructure — Examples and Labs

The chapter labs should be completed in order:

1. Create a timing aspect for service methods.
2. Add an audit aspect that records method inputs without logging secrets.
3. Reproduce self-invocation and repair the design by extracting a separate bean.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
