# Messaging: Kafka, AMQP, RabbitMQ, and Pulsar — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — OrderPlaced producer/consumer

**Problem:** Publish an OrderPlaced event and consume it to reserve inventory.

**Reference approach:** Reference solution: define a versioned event schema, stable event ID, partition key by order ID, and consumer idempotency table. Test duplicate delivery and consumer restart.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — Bounded retry and DLT

**Problem:** Retry transient failures with bounded backoff and dead-letter exhausted messages.

**Reference approach:** Reference solution: classify retryable vs permanent exceptions, cap attempts, include original topic/partition/offset/correlation ID, and add a re-drive tool with audit.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — Transactional outbox

**Problem:** Write order state and outbox event in one transaction; relay and publish.

**Reference approach:** Reference solution: insert both rows atomically, claim a bounded batch with locking/lease, publish, and mark sent. Simulate crash before/after publish to prove duplicate-safe consumption.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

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

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
