# Spring AOP and Proxy-Based Infrastructure — Internal Working and Debugging

## Execution trace

At bean post-processing time, Spring discovers eligible advisors, evaluates class/method pointcuts, and creates a JDK interface proxy or class-based proxy. A caller invokes the proxy; interceptors run in order; the invocation proceeds to the target; return values or exceptions flow back through the chain. Self-invocation calls the target directly and bypasses the outer proxy.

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

1. Self-invocation bypasses a proxy; extract the advised method to another bean or use an intentional programmatic boundary.
2. Final classes/methods can block class-based proxying. Prefer interfaces where useful and verify proxy strategy rather than changing visibility blindly.
3. Advice order changes transaction and retry behavior. Document whether a retry repeats inside or outside a transaction.
4. A broad pointcut can instrument health checks, framework callbacks, or sensitive methods; use package and annotation boundaries.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
