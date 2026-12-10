# Spring Framework Core and IoC Container — Internal Working

## Execution model

The container reads configuration metadata into bean definitions, resolves dependencies, creates objects, populates properties, applies aware callbacks and bean post-processors, initializes instances, and manages destruction callbacks. A singleton means one managed instance per bean definition per container—not one instance per JVM. Most annotation-driven features are implemented by infrastructure post-processors registered during context refresh.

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
