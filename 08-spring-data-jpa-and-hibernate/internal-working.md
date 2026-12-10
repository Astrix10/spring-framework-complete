# Spring Data JPA and Hibernate — Internal Working and Debugging

## Execution trace

A repository call runs within a persistence context associated with the EntityManager. Loading an entity places it in managed state. Mutations are detected through dirty checking; flush synchronizes SQL before commit or when required by query/flush mode. Commit finalizes the transaction. Lazy relationships may trigger additional queries while the persistence context is open, which is why fetch planning must be explicit.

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

1. N+1 creates one additional query per parent/child access. Capture SQL/query counts, then use a fetch join/entity graph or batch fetch for the use case.
2. LazyInitializationException means data was accessed outside an open persistence context. Define the needed read model at the service boundary; do not reflexively enable Open Session in View.
3. Lost update occurs when concurrent writes overwrite each other. Add @Version and handle optimistic-lock exceptions or use deliberate pessimistic locking.
4. Cascade ALL can delete records unexpectedly. Define aggregate ownership and cascade only operations that match lifecycle ownership.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
