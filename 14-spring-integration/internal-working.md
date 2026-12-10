# Spring Integration and Enterprise Integration Patterns — Internal Working and Debugging

## Execution trace

A producer sends a Message to a MessageChannel. A channel determines dispatch semantics (direct, publish-subscribe, queue, executor, and so on). An endpoint invokes a handler such as transformer, filter, router, splitter, aggregator, or service activator. Pollers trigger inbound sources; error channels and advice handle failures.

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

1. An executor channel changes ordering and transaction context. Make ordering and idempotency explicit when moving to async dispatch.
2. A splitter creates many messages and an aggregator waits for completion. Use correlation/release strategy and timeout to avoid leaks.
3. A poller repeatedly reads the same file after crash. Use atomic file movement, idempotent import keys, and recovery folders.
4. An error channel is configured but no one handles errors. Test failure propagation and ensure failed messages are observable and recoverable.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
