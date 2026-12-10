# Spring AI — Examples and Labs

The chapter labs should be completed in order:

1. Build a ChatClient endpoint using an environment-supplied provider key.
2. Create a document ingestion pipeline and a PGVector-backed RAG query.
3. Add citations and measure retrieval quality on a small evaluation set.
4. Expose a read-only internal API as a controlled @Tool.
5. Build an MCP client and a small MCP server.
6. Add session memory with retention limits and tenant isolation.
7. Add prompt-injection tests using malicious retrieved documents.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
