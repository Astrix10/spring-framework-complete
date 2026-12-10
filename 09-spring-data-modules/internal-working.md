# Spring Data Modules Beyond JPA — Internal Working and Debugging

## Execution trace

Spring Data Commons contributes repository discovery, mapping conventions, paging/sorting abstractions, and auditing integration. Each module supplies store-specific converters, templates, query derivation, and repository implementations. At runtime the repository proxy translates method calls into the selected store's operation model; query capabilities and transaction semantics remain store-specific.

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

1. A cache key omits tenant or locale and leaks data across contexts. Include all data-isolation dimensions in keys and enforce authorization independently.
2. A Redis cache entry remains stale after an update. Define invalidation/update strategy and TTL; test concurrent update/read behavior.
3. Elasticsearch results lag behind the write model. Communicate eventual consistency and provide a read-after-write strategy if required.
4. A repository method assumes an unsupported join/query pattern. Use the store's native query/template and document the access pattern.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
