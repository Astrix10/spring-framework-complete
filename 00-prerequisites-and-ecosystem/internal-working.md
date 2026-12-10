# Prerequisites and the Spring Ecosystem — Internal Working and Debugging

## Execution trace

Start at the build: Maven resolves direct and transitive dependencies, applies dependency management and plugin configuration, compiles source, runs tests, and packages an artifact. At runtime the JVM loads classes from that artifact and its dependencies. Spring then interprets configuration metadata and manages application objects. HTTP requests, SQL connections, and broker messages cross separate protocol and infrastructure boundaries; Spring abstractions do not remove those boundaries.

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

1. A dependency works in an IDE but fails in CI because the local Maven cache or JDK differs. Pin the JDK/build tool and use the Maven Wrapper.
2. A manually overridden transitive library creates binary incompatibility. Inspect dependency:tree and the framework release train before overriding.
3. A test passes with H2 but production PostgreSQL behaves differently. Use the production database engine in integration tests for database-specific semantics.
4. A retry repeats a non-idempotent POST. Define idempotency at the API/business boundary before adding retries.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
