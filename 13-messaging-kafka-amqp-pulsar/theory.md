# Messaging: Kafka, AMQP, RabbitMQ, and Pulsar — Theory

## Purpose
Build event-driven systems with Spring for Apache Kafka, Spring AMQP, and Pulsar integrations, including reliable consumers, retry/DLT patterns, and idempotent processing.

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

## Pulsar and the Boot 4.2 baseline
Spring for Apache Pulsar remains a Spring project, but Boot's legacy Pulsar auto-configuration is deprecated in Boot 4.2 in favour of `pulsar-spring`. Keep broker, client, and integration versions explicit. See [the migration note](boot-4-pulsar-note.md).

## Design guidance
- Model delivery as at-least-once unless the complete end-to-end system proves a stronger guarantee.
- Use idempotent consumers and durable deduplication for business effects.
- Bound retries; route poison messages to a dead-letter destination and define replay procedures.
- Avoid logging payloads that contain secrets or personal data.
- Test real broker semantics with broker-backed integration tests.

## Common mistakes
- Treating an annotation as magic without understanding listener container and acknowledgement behaviour.
- Assuming Kafka transactions atomically commit a separate relational database transaction.
- Retrying a non-idempotent command without an idempotency strategy.
- Using an unbounded retry loop during an outage.
- Treating a dead-letter queue as a complete operational policy without monitoring and replay ownership.

## Key takeaway
Broker delivery, database commit, and business effect are separate boundaries. Design for duplicates and partial failure using idempotency, outbox/inbox, retry limits, and explicit recovery operations.
