# Spring Security — Examples and Labs

The chapter labs should be completed in order:

1. Secure Order Service with role-based access.
2. Configure a JWT resource server and test issuer/audience validation.
3. Demonstrate CSRF protection for browser form flows and why API choices differ.
4. Add method-level authorization for order cancellation.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
