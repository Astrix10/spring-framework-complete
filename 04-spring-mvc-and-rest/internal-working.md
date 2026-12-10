# Spring MVC and REST APIs — Internal Working and Debugging

## Execution trace

The servlet container routes the HTTP request to DispatcherServlet. HandlerMappings find a matching handler; a HandlerAdapter invokes it. Argument resolvers bind path/query/header/body values; message converters deserialize JSON. Return-value handlers and converters serialize the result. Exception resolvers and ControllerAdvice translate failures into HTTP responses.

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

1. A controller returns an entity and triggers lazy-loading or data leakage. Map to a response DTO inside a deliberate transactional/query boundary.
2. A POST is retried after a timeout and creates duplicates. Add an idempotency key or a business uniqueness constraint.
3. An exception produces inconsistent error JSON. Centralize mapping and test status, media type, and stable error code.
4. A controller test only mocks the method and never tests binding. Use MVC slice tests for JSON, validation, routing, and error handling.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
