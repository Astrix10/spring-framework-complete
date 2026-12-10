# Spring WebFlux and Reactive Programming — Internal Working and Debugging

## Execution trace

A WebFlux request is dispatched through DispatcherHandler. Reactive handlers return Publisher values; the runtime subscribes and writes signals as they arrive. Reactor operators build a pipeline; subscription initiates it, demand controls emission, cancellation stops downstream interest, and scheduler boundaries determine where work runs. Event-loop threads must not be blocked by long blocking operations.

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

1. Calling block() in a reactive request path can deadlock or stall event loops. Keep composition reactive and use a controlled scheduler only for unavoidable blocking APIs.
2. Retrying every error can amplify an outage. Retry only classified transient failures, cap attempts, use backoff/jitter, and respect an overall deadline.
3. An unbounded Flux can overwhelm downstream consumers. Apply backpressure-aware operators and bounded buffers.
4. Context stored in ThreadLocal may be lost across scheduler switches. Use Reactor Context or supported context-propagation mechanisms.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
