# Testing Spring Applications — Internal Working and Debugging

## Execution trace

JUnit discovers and runs tests; Spring TestContext manages application contexts and caches them based on configuration. Boot test slices create focused contexts with selected auto-configuration. MockMvc exercises MVC dispatch without a live server. Testcontainers provisions real dependencies in disposable containers; contract tests verify compatibility between independently deployed services.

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

1. A test only asserts that a mock was called, not the observable contract. Assert returned state, HTTP response, or persisted effects.
2. A full Boot context makes a tiny test slow and brittle. Use a slice or unit test when full wiring is not required.
3. A test passes against H2 but fails on PostgreSQL. Use Testcontainers with the production database engine for dialect/locking/index behavior.
4. Async tests sleep for arbitrary durations. Use eventual assertions with bounded deadlines or controllable schedulers/clocks.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
