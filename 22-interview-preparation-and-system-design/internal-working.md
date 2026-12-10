# Spring Interview Preparation and System Design — Internal Working and Debugging

## Execution trace

Clarify functional and non-functional requirements, estimate scale, define API/data contracts, assign ownership, choose synchronous versus asynchronous boundaries, and map critical failure paths. For a Spring service, trace an inbound request through security, MVC, application service, transaction, persistence, and event publication. Use diagrams to expose dependencies and consistency boundaries.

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

1. Listing annotations without explaining runtime behavior signals memorization. Trace the actual call/lifecycle sequence.
2. Saying exactly once without naming the transaction boundary overclaims correctness. Explain broker offset, DB commit, and deduplication separately.
3. Drawing microservices before clarifying data ownership creates distributed coupling. Start with capabilities and consistency constraints.
4. Overexplaining before answering obscures the point. Lead with a direct answer, then mechanism, example, and trade-off.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
