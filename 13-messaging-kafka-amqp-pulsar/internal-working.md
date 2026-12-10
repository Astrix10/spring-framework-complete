# Messaging: Kafka, AMQP, RabbitMQ, and Pulsar — Internal Working and Debugging

## Execution trace

A producer serializes an event and publishes it to a destination. Broker routing/partitioning determines where it is stored. A consumer receives a delivery and processes it; acknowledgement/offset commit determines when the broker may consider it complete. Retry and dead-letter flows classify repeated failures. The transactional outbox stores business state and the event record in one database transaction, then a relay publishes the event.

## What to inspect

1. **Configuration:** resolved properties, selected profile, dependency versions, and auto-configuration/registration conditions.
2. **Object or request boundary:** which Spring component receives the call first, and which adapter/resolver/interceptor runs next.
3. **Resource ownership:** who opens/closes the connection, subscription, context, thread, or stream?
4. **Failure mapping:** where are exceptions translated, retried, rolled back, acknowledged, or returned?
5. **Evidence:** logs, metrics, traces, query counts, thread dumps, broker offsets, or test output.

## Debugging playbook

1. Reproduce the issue with the smallest test or request.
2. State the expected lifecycle/contract as a sequence of steps.
3. Add a breakpoint or telemetry at the boundary—not everywhere.
4. Compare expected and actual execution order.
5. Check the relevant Spring proxy/context/resource boundary.
6. Fix the underlying design/configuration and add a regression test.

## Chapter-specific failure catalogue

1. A consumer is redelivered after it committed a database write but before acknowledgement. Deduplicate event IDs in the same transaction as the business effect.
2. A retry topic changes ordering. Use per-key ordering rules, retry partitioning, and state transitions that tolerate delayed events.
3. An outbox relay publishes twice after restart. Consumers must be idempotent; relay checkpoints alone do not guarantee exactly-once side effects.
4. A poison message blocks a partition/queue. Bound retries, route to DLT, capture diagnostic metadata, and define re-drive procedures.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
