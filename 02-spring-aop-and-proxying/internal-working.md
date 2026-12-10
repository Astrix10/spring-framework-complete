# Spring AOP and Proxy-Based Infrastructure — Internal Working

## Execution model

Spring AOP is primarily runtime proxy-based. A caller invokes a proxy, which runs an interceptor chain and then delegates to the target. Advice only runs when invocation crosses the proxy boundary. A direct this.method() call bypasses the proxy, so annotations on that internal call are not automatically applied.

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
