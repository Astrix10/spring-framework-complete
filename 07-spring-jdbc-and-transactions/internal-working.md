# Spring JDBC and Transaction Management — Internal Working and Debugging

## Execution trace

A call enters a transactional proxy, which asks the configured transaction manager to begin or join a transaction. The manager binds a connection/resource to the execution context. JdbcClient/JdbcTemplate obtains that transactional connection, executes parameterized SQL, and returns. On success the interceptor commits; on eligible failure it rolls back according to rollback rules. Self-invocation can bypass the interceptor.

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

1. Self-invocation means the transactional proxy is not entered. Place the operation on a separate bean or use TransactionTemplate deliberately.
2. A checked exception does not roll back by default in the common default rule. Specify rollbackFor when business semantics require it.
3. A REQUIRES_NEW operation can exhaust the pool when many outer transactions retain connections. Model pool capacity and transaction duration.
4. A read-modify-write sequence loses updates under concurrency. Use conditional SQL, optimistic version columns, or appropriate locking.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
