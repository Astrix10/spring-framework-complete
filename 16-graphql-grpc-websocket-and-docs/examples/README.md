# GraphQL, gRPC, WebSocket, and API Documentation — Examples and Labs

The chapter labs should be completed in order:

1. Build a GraphQL query and mutation for orders.
2. Add DataLoader-style batching to avoid resolver N+1.
3. Define a Protobuf service contract and a unary RPC.
4. Publish STOMP notifications for order status changes.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
