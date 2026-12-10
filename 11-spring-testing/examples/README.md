# Testing Spring Applications — Examples and Labs

The chapter labs should be completed in order:

1. Build an MVC slice suite for Order Controller.
2. Test JPA repository constraints with Testcontainers PostgreSQL.
3. Write a security test matrix for anonymous, user, and admin roles.
4. Create a consumer contract for the Order API.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
