# Messaging: Kafka, AMQP, RabbitMQ, and Pulsar — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — OrderPlaced producer/consumer

Publish an OrderPlaced event and consume it to reserve inventory.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: define a versioned event schema, stable event ID, partition key by order ID, and consumer idempotency table. Test duplicate delivery and consumer restart.

## Lab walkthrough 2 — Bounded retry and DLT

Retry transient failures with bounded backoff and dead-letter exhausted messages.

**Reference solution**

Reference solution: classify retryable vs permanent exceptions, cap attempts, include original topic/partition/offset/correlation ID, and add a re-drive tool with audit.

## Lab walkthrough 3 — Transactional outbox

Write order state and outbox event in one transaction; relay and publish.

**Reference solution**

Reference solution: insert both rows atomically, claim a bounded batch with locking/lease, publish, and mark sent. Simulate crash before/after publish to prove duplicate-safe consumption.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
