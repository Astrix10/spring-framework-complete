# Messaging: Kafka, AMQP, RabbitMQ, and Pulsar — Complete Theory Guide

> **Learning intent:** Build reliable event-driven workflows with explicit delivery, ordering, idempotency, retry, dead-letter, and migration semantics.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

A broker transports messages; it does not make consumer side effects exactly once. A producer may time out after the broker accepted a message; a consumer may commit business data but fail before acknowledging. Correctness comes from idempotency, transactional boundaries, deduplication, and clear retry policy.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Queue versus log:** A queue distributes work among competing consumers; a partitioned log retains ordered records per partition and supports independent consumer groups/replay.
- **Kafka partition and offset:** A key determines partition affinity; order is per partition. Consumer groups assign partitions to members and commit offsets to record progress.
- **RabbitMQ routing and acknowledgement:** Exchanges route to queues using bindings. Consumer acknowledgements, prefetch, publisher confirms, TTL, and dead-letter exchanges shape reliability.
- **Idempotent consumer:** Store a message/event ID with the business effect in one transaction or use a natural uniqueness constraint. Repeated delivery becomes a no-op.
- **Outbox and saga:** Write domain state and outbox record atomically; publish asynchronously. Use saga compensation or state transitions for multi-service workflows.

## 3. Runtime / execution model

A producer serializes an event and publishes it to a destination. Broker routing/partitioning determines where it is stored. A consumer receives a delivery and processes it; acknowledgement/offset commit determines when the broker may consider it complete. Retry and dead-letter flows classify repeated failures. The transactional outbox stores business state and the event record in one database transaction, then a relay publishes the event.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
@Entity
@Table(name = "processed_message",
       uniqueConstraints = @UniqueConstraint(columnNames = "messageId"))
class ProcessedMessage {
    @Id @GeneratedValue private Long id;
    @Column(nullable = false) private String messageId;
    protected ProcessedMessage() {}
}

@Service
class OrderEventHandler {
    private final JdbcClient jdbc;
    private final InventoryService inventory;

    OrderEventHandler(JdbcClient jdbc, InventoryService inventory) {
        this.jdbc = jdbc;
        this.inventory = inventory;
    }

    @Transactional
    public void handle(OrderPlaced event) {
        int inserted = jdbc.sql("""
            insert into processed_message(message_id)
            values (:id) on conflict (message_id) do nothing
            """).param("id", event.eventId()).update();
        if (inserted == 0) return;
        inventory.reserve(event.orderId(), event.lines());
    }
}
```

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Choose Kafka when retained ordered streams, replay, and independent consumer groups matter; choose RabbitMQ when flexible routing and queue/work distribution are central; choose Pulsar for its own subscription/storage architecture and ecosystem. Pin the integration and broker version. The Spring for Apache Pulsar project transition is a migration consideration; follow the chapter note and current project coordinates rather than copying old starter examples.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- A consumer is redelivered after it committed a database write but before acknowledgement. Deduplicate event IDs in the same transaction as the business effect.
- A retry topic changes ordering. Use per-key ordering rules, retry partitioning, and state transitions that tolerate delayed events.
- An outbox relay publishes twice after restart. Consumers must be idempotent; relay checkpoints alone do not guarantee exactly-once side effects.
- A poison message blocks a partition/queue. Bound retries, route to DLT, capture diagnostic metadata, and define re-drive procedures.

## 7. Testing strategy

Test at the boundary where the claim is made. Use a unit test for deterministic business rules; a Spring slice for framework binding/configuration; a full application test for wiring; and real infrastructure (typically Testcontainers or an equivalent controlled environment) when database, broker, or protocol semantics are part of the requirement. Include negative cases and failure paths, not only the happy path.

## 8. Production checklist

- [ ] Configuration is typed, validated, and externalized; secrets are not committed.
- [ ] Timeouts, retries, resource limits, and failure semantics are explicit where relevant.
- [ ] Logs/metrics/traces expose useful behavior without leaking payloads or credentials.
- [ ] Tests cover success, invalid input, missing resources, concurrency/failure, and boundary conditions.
- [ ] Dependency versions follow the repository's [version matrix](../VERSION-MATRIX.md) and official release-train compatibility.
- [ ] The design explains its consistency, idempotency, and recovery guarantees.

## 9. Self-check

Without looking at the code, explain the mental model, draw the execution path, identify two failure modes, and justify one alternative design. Then answer the questions in [answers and explanations](questions/answers-and-explanations.md).
