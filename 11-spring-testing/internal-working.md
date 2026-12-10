# Testing Spring Applications — Internal Working

## Execution model

The TestContext framework caches ApplicationContexts using a key derived from test configuration. Context reuse improves speed but makes mutable static test state and careless context customizers dangerous. A slice loads only a selected part of the application; integration tests should exercise real infrastructure boundaries when those boundaries are the subject of the test.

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
