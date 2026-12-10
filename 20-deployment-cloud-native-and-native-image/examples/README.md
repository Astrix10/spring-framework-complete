# Deployment, Cloud-Native Spring, and Native Images — Examples and Labs

The chapter labs should be completed in order:

1. Containerize Order Service as a non-root image.
2. Deploy to a local Kubernetes cluster with health probes.
3. Build an AOT/native image and document unsupported dynamic features.
4. Create a canary rollout and rollback checklist.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
