# Spring Boot — Internal Working and Debugging

## Execution trace

SpringApplication prepares the environment, creates the appropriate ApplicationContext, loads initializers/listeners, registers sources, refreshes the context, and runs runners. Auto-configuration is imported as configuration metadata and activated through conditions such as class presence, missing bean, and property values. Application-defined beans commonly override defaults through missing-bean conditions.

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

1. An expected bean is absent because a condition did not match. Inspect the condition evaluation report and classpath instead of adding duplicate bean declarations.
2. A profile-specific property silently wins over an environment default. Inspect effective property sources and test profile combinations.
3. An application starts locally but fails in deployment due to missing required configuration. Validate startup-critical properties and fail fast.
4. Health checks report UP while dependencies are unusable. Separate liveness from readiness and define which dependencies gate readiness.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
