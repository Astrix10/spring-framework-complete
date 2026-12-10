# Spring Batch — Examples and Labs

The chapter labs should be completed in order:

1. Build a CSV-to-PostgreSQL import job.
2. Add validation, skip rules, retry rules, and an error file.
3. Restart a failed job from its last committed checkpoint.
4. Partition a job by customer or date range.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
