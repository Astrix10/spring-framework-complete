# Spring Cloud and Distributed Systems — Internal Working and Debugging

## Execution trace

A caller resolves a logical service name to an instance through a discovery/load-balancing layer, sends a request through a gateway or client, and observes a network result. Timeouts bound waiting; retries repeat selected operations; circuit breakers stop calls when failure thresholds are exceeded; bulkheads isolate resource pools. Config clients retrieve versioned configuration, and contracts test producer/consumer assumptions.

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

1. Retry storms multiply load during an outage. Cap retries, use jitter, exponential backoff, and a global request deadline.
2. A circuit breaker fallback returns fake success and hides data loss. Fallbacks must have explicit degraded semantics and be observable.
3. Central configuration changes unexpectedly across instances. Version configuration, use gradual rollout, and record effective config without exposing secrets.
4. A gateway becomes a single bottleneck. Scale it, monitor queue/latency, and keep business logic in domain services.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
