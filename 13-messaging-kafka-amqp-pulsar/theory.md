# Messaging: Kafka, AMQP, RabbitMQ, and Pulsar — Theory

## Purpose

Build event-driven systems with Spring for Apache Kafka, Spring AMQP, Pulsar, reliable consumers, retry/DLT patterns, and idempotent processing.

## Core concepts
- Messaging fundamentals: command, event, queue, topic, pub/sub and competing consumers
- Spring Kafka: KafkaTemplate, @KafkaListener, listener containers and consumer groups
- Partitions, keys, ordering, offset commits, rebalances and lag
- Retries, backoff, DefaultErrorHandler, dead-letter topics and recovery
- Kafka transactions, idempotent producers and exactly-once limitations
- Spring AMQP: RabbitTemplate, @RabbitListener, exchanges, queues and bindings
- Acknowledgements, prefetch, DLX, TTL, quorum queues and publisher confirms
- Spring for Apache Pulsar: topics, subscriptions, schemas and acknowledgements
- Serialization, schema evolution, message headers and correlation IDs
- Transactional outbox, inbox deduplication, idempotent consumers and sagas
- Test brokers, Testcontainers and operational monitoring

## Execution model

A broker acknowledgement is not the same as a business transaction commit. A consumer can process a record, commit the database transaction, and fail before acknowledging; a duplicate delivery is then possible. Idempotent handlers and outbox/inbox patterns make these boundary conditions explicit.

## Design and implementation guidance

- Keep framework boundaries explicit and separate transport, application, domain, persistence, and integration responsibilities.
- Make failure behaviour visible: timeouts, retries, transaction boundaries, validation, and error contracts must be intentional.
- Keep configuration external and typed. Never store secrets in source control.
- Add tests at the boundary where behaviour matters, using real infrastructure where the infrastructure itself is under test.

## Common mistakes

- Treating an annotation as magic without understanding the container, proxy, lifecycle, or execution boundary behind it.
- Mixing dependency versions instead of using the compatible BOM or release train.
- Putting all business logic in controllers or repository interfaces.
- Assuming an in-memory test proves production database, broker, or cloud behaviour.
- Logging credentials, personal data, tokens, or untrusted prompts.

## Key takeaway

A broker acknowledgement is not the same as a business transaction commit. A consumer can process a record, commit the database transaction, and fail before acknowledging; a duplicate delivery is then possible. Idempotent handlers and outbox/inbox patterns make these boundary conditions explicit.
