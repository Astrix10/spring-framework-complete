# Messaging: Kafka, AMQP, RabbitMQ, and Pulsar — Examples and Labs

The chapter labs should be completed in order:

1. Create a Kafka producer and consumer for order events.
2. Add bounded retries and a dead-letter topic.
3. Implement an outbox table and publisher relay.
4. Build a RabbitMQ routing example with direct and topic exchanges.

## Lab standard

Each implementation should include a short problem statement, dependency/version notes, source code with professional Javadoc on public APIs, exact run commands, expected output, tests, and at least two experiments. Do not commit credentials. Prefer Testcontainers or documented local service instructions when a real database, broker, or vector store is required.

## Suggested tools

- Java 21 and Maven Wrapper
- IntelliJ IDEA or VS Code
- JUnit 5, Mockito, AssertJ
- Docker/Testcontainers for infrastructure-backed tests
- curl or HTTP client for API verification
