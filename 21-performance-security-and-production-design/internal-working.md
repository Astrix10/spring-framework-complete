# Performance, Security, and Production Design — Internal Working and Debugging

## Execution trace

A request consumes a budget across CPU, heap, threads, database connections, locks, network calls, and downstream queues. Profiling identifies the dominant bottleneck. Capacity models relate concurrency and service time to required resources. Security review maps assets, trust boundaries, threats, controls, and detection/response.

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

1. Increasing pool size worsens database contention and p99. Measure DB saturation and connection wait before raising max connections.
2. An unbounded executor queue hides overload until memory exhaustion. Bound queues and define rejection/backpressure behavior.
3. Cache stampede sends many simultaneous misses to the database. Use request coalescing, locks, stale-while-revalidate, or probabilistic refresh as appropriate.
4. A URL-fetch feature allows SSRF to metadata/private ranges. Validate destinations, resolve and re-check IPs, block internal ranges, and control redirects/DNS rebinding.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
