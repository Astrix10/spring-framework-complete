# Performance, Security, and Production Design — Examples and Labs

The chapter labs should be completed in order:

1. Load-test an API and identify the bottleneck using traces and profiles.
2. Tune connection-pool size using a concurrency model.
3. Add cache stampede protection and test stale-data behaviour.
4. Run a security checklist against an API service.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
