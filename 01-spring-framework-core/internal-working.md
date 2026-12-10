# Spring Framework Core and IoC Container — Internal Working and Debugging

## Execution trace

During refresh, the context prepares its BeanFactory, registers configuration and infrastructure processors, parses configuration classes, scans components, and creates BeanDefinitions. Non-lazy singleton creation then resolves constructor dependencies, instantiates objects, populates properties, invokes aware callbacks, applies BeanPostProcessors before and after initialization, and registers destruction callbacks. This is a lifecycle sketch; exact callback ordering depends on infrastructure and bean type.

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

1. NoUniqueBeanDefinitionException means the dependency graph has multiple candidates and no unambiguous selection; add a qualifier or explicit primary choice rather than relying on component naming accidents.
2. A circular dependency usually indicates responsibilities are tangled. Break the cycle with a domain/application boundary or event, not a lazy annotation as the first fix.
3. A prototype injected into a singleton does not become fresh per method call. Use ObjectProvider or a scoped proxy when repeated lookup is truly required.
4. A @Transactional or @Async method may be called on `this`; self-invocation bypasses the proxy and therefore the interceptor.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
