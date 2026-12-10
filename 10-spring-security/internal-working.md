# Spring Security — Internal Working and Debugging

## Execution trace

The servlet container delegates through DelegatingFilterProxy into FilterChainProxy. SecurityFilterChain selection determines the filters for a request. Authentication filters extract credentials and delegate to AuthenticationManager/ProviderManager; successful authentication populates SecurityContext. Authorization filters evaluate request matchers/authorities before the controller. Method security can apply additional checks at service methods.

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

1. A token signature is valid but the token was issued for another audience. Validate issuer and audience, not only signature and expiry.
2. A route matcher is too broad and shadows a more specific rule. Order matchers deliberately and test anonymous/user/admin cases.
3. CORS is disabled/enabled as a substitute for CSRF. Treat them as different browser security controls.
4. A method-level expression is bypassed due to proxy self-invocation. Keep protected operations on externally invoked Spring beans and test the service boundary.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
