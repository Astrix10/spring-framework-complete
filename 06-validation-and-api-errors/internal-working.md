# Validation, Binding, and API Error Contracts — Internal Working and Debugging

## Execution trace

The MVC argument resolver deserializes the body, applies binding/conversion, then invokes Bean Validation when configured through `@Valid` or `@Validated`. Constraint violations are translated into binding or method-validation exceptions. ControllerAdvice maps those exceptions into an API error contract; domain services must still enforce invariants when called outside HTTP.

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

1. An attacker submits an enormous list or string. Enforce body-size, collection-size, and field-length limits at multiple layers.
2. A custom validator depends on mutable state or a remote API. Keep validators deterministic and fast; remote business checks belong in an application service.
3. An error response includes rejected values or internal exception detail. Return field names and safe codes, not raw values or stack traces.
4. A domain operation is invoked from a message listener and skips MVC validation. Enforce domain invariants inside the application/domain boundary.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
