# Messaging: Kafka, AMQP, RabbitMQ, and Pulsar — Interview Preparation

## Answer structure

1. **Definition:** state what the feature is and what problem it addresses.
2. **Mechanism:** describe the actual lifecycle, proxy, request, data, or messaging flow.
3. **Example:** give a short realistic use case and code-level detail.
4. **Trade-off:** name a limitation, failure mode, or alternative.
5. **Production check:** explain how you test, monitor, and secure it.

## Questions to practise aloud

1. What is the difference between a queue and a log?
2. How does a Kafka consumer group work?
3. What determines ordering in Kafka?
4. What is at-least-once delivery?
5. Why can duplicate messages occur?
6. What is a dead-letter queue/topic?
7. What is the transactional outbox pattern?
8. What is a publisher confirm in RabbitMQ?

## Scenario prompt

Build event-driven systems with Spring for Apache Kafka, Spring AMQP, Pulsar, reliable consumers, retry/DLT patterns, and idempotent processing. Describe how you would apply this capability in a production service. Include architecture, failure handling, tests, observability, security, and upgrade considerations.
