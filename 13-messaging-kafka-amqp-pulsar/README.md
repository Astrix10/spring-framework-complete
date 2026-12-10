# Chapter 13 — Messaging: Kafka, AMQP, RabbitMQ, and Pulsar

**Stage:** Integration and messaging  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Build event-driven systems with Spring for Apache Kafka, Spring AMQP, and Pulsar integrations, including reliable consumers, retry/DLT patterns, and idempotent processing.

## Learning objectives
- [ ] Choose queue versus log-based messaging for a use case.
- [ ] Build producers and consumers with error handling, transactions, and observability.
- [ ] Explain delivery semantics, ordering, partitioning, offsets, acknowledgements, and idempotency.
- [ ] Design outbox, inbox, retry, and dead-letter strategies.
- [ ] Distinguish Spring broker projects from Boot-specific auto-configuration and migration paths.

## Study order
1. Read [theory](theory.md).
2. Review the [Boot 4.2 Pulsar integration note](boot-4-pulsar-note.md).
3. Trace the relevant [internal workings](internal-working.md).
4. Run and modify the [examples and labs](examples/README.md).
5. Attempt the [exercises](exercises/questions.md).
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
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

## Practical labs
1. Create a Kafka producer and consumer for order events.
2. Add bounded retries and a dead-letter topic.
3. Implement an outbox table and publisher relay.
4. Build a RabbitMQ routing example with direct and topic exchanges.
5. Add a Pulsar lab only after pinning a Boot-compatible `pulsar-spring` integration and broker version.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
