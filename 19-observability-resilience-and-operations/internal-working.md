# Observability, Resilience, and Operations — Internal Working and Debugging

## Execution trace

Spring Boot Actuator exposes operational endpoints; Micrometer Observation/metrics records timers, counters, gauges, and traces. Context propagation carries trace/correlation identifiers across supported boundaries. Resilience policies wrap downstream calls with timeouts, retries, circuit breakers, bulkheads, and rate limits; dashboards and alerts compare signals against SLOs.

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

1. High-cardinality metrics create cost and memory issues. Avoid identifiers and unbounded label values.
2. A readiness probe depends on every optional downstream and removes all instances during a minor outage. Define readiness according to whether the instance can safely serve core traffic.
3. Retries mask latency and amplify load. Set budgets and alert on retry rates, not just final success.
4. A trace disappears at a message boundary. Propagate trace context in message headers and test consumer instrumentation.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
