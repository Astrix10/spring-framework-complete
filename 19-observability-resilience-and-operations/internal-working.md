# Observability, Resilience, and Operations — Internal Working

## Execution model

Metrics describe aggregated measurements, logs record discrete events, and traces connect work across boundaries. High-cardinality labels can overwhelm metrics backends. Retry policies amplify load during outages unless bounded by an end-to-end timeout budget and retry budget.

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
