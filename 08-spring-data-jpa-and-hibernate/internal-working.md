# Spring Data JPA and Hibernate — Internal Working

## Execution model

Hibernate tracks managed entity state inside the persistence context. At flush time it detects changes and emits SQL; flush is not the same as transaction commit. Lazy relationships are usually proxies or collection wrappers whose access may trigger SQL. Fetch planning should be based on use cases, not a blanket switch to eager relationships.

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
