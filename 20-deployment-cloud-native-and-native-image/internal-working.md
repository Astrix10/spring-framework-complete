# Deployment, Cloud-Native Spring, and Native Images — Internal Working and Debugging

## Execution trace

CI compiles/tests/packages the application and builds an OCI image. The deployment platform schedules pods/containers, injects configuration/secrets, routes traffic through services/ingress, and evaluates startup/readiness/liveness probes. A rollout replaces instances gradually; graceful shutdown stops new work and drains in-flight requests. Native images add ahead-of-time analysis and runtime hints for dynamic features.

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

1. A container runs as root and has broad filesystem access. Use a dedicated non-root user and read-only filesystem where possible.
2. Readiness becomes true before critical initialization completes. Gate readiness on required startup work and test rollout behavior.
3. A new deployment is healthy but schema migration is incompatible with old instances. Use expand/contract migrations and backward-compatible rolling changes.
4. Native image misses reflective resources. Add runtime hints and native integration tests for the exact dynamic paths.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
