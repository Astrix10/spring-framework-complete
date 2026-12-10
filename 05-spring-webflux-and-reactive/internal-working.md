# Spring WebFlux and Reactive Programming — Internal Working

## Execution model

WebFlux is built around asynchronous non-blocking processing and Reactive Streams. A publisher does not perform useful work merely because it was declared; subscription drives execution. Backpressure lets downstream consumers signal demand. A blocking JDBC/JPA call on an event-loop thread can destroy the scalability benefits of the reactive stack.

## What to inspect while debugging

- Dependency tree and the selected Spring release line.
- ApplicationContext condition report and bean definitions when startup wiring is unexpected.
- Logs, metrics, traces, and exception cause chain around the failing boundary.
- Thread, transaction, request, and security-context boundaries.
- Database queries, broker offsets/acknowledgements, and external API timeouts when relevant.

## Debugging drill

1. Reproduce the issue with the smallest focused test.
2. State the expected framework lifecycle or execution path.
3. Add targeted logging or a breakpoint at the boundary.
4. Identify whether the fault is configuration, lifecycle, data, concurrency, security, or external infrastructure.
5. Fix the root cause and add a regression test.
