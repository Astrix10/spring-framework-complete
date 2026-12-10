# Messaging: Kafka, AMQP, RabbitMQ, and Pulsar — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. What delivery guarantee does Kafka provide?

**Model answer**

Kafka provides durable log and consumer offset semantics, with idempotent/transactional producer options in supported configurations. End-to-end exactly-once effects across an external database require coordinated design; consumer side effects still need idempotency.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. Why is a consumer idempotent?

**Model answer**

Because redelivery is normal after crashes, timeouts, or acknowledgement failures. Persist a unique event/message ID with the business change so duplicate delivery does not repeat the effect.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. Why use the transactional outbox?

**Model answer**

It atomically persists business state and the intent to publish an event in one database transaction, avoiding the dual-write gap between database commit and broker publish.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. Kafka ordering scope?

**Model answer**

Kafka guarantees ordering within a partition, not globally across all partitions. Use a key that groups events needing order and design consumers for rebalances and delayed retries.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. What belongs in a dead-letter record?

**Model answer**

The original payload plus safe metadata such as destination, partition/offset, event ID, attempt count, failure category, timestamp, and correlation ID. Define retention, access control, and controlled re-drive.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.


## Scenario questions

1. **Production incident:** A feature based on this chapter starts failing after deployment. What evidence would you gather first, and which execution boundary would you inspect?
2. **Scale:** Traffic increases by an order of magnitude. Which resource becomes the likely bottleneck, and how would you verify it?
3. **Correctness:** A request/message may be repeated after a timeout or crash. How do you preserve correctness?
4. **Design review:** What simpler alternative could meet the same requirement, and what would justify choosing the more complex Spring capability?

## Interview scoring rubric

- **2 points — Definition:** correct concept and responsibility.
- **2 points — Mechanism:** accurately describes lifecycle/request/data flow.
- **2 points — Example:** uses a credible code or production example.
- **2 points — Failure mode:** identifies a realistic edge case and mitigation.
- **2 points — Trade-off:** compares alternatives and explains why the chosen approach fits.

Target: 8/10 or higher, with no critical correctness gap.
