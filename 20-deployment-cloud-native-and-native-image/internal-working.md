# Deployment, Cloud-Native Spring, and Native Images — Internal Working

## Execution model

AOT processing moves some discovery work to build time and generates metadata or code needed by native compilation. Dynamic reflection, proxies, resources, and serialization may need runtime hints. Native images trade a different build and diagnostic profile for faster startup and lower memory in suitable workloads.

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
