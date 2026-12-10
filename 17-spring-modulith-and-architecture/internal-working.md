# Spring Modulith and Modular Monolith Architecture — Internal Working and Debugging

## Execution trace

Spring Modulith identifies application modules from package structure and module metadata. Verification checks allowed dependencies and cycles. Application events allow modules to publish facts without depending directly on every consumer. Event publication registries and transactional event handling help manage reliability, but external delivery still needs durable integration design.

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

1. A module imports another module's internal repository/entity. Expose a use-case interface or event instead.
2. A shared common package becomes a dumping ground. Share only stable, semantically meaningful types; keep module-specific models local.
3. Module events are assumed to be durable external events. Clarify whether in-process publication is enough or an outbox is required.
4. A microservice is extracted before data ownership is clear. First establish module boundaries and identify the independent consistency/security/scale need.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
