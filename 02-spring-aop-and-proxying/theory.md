# Spring AOP and Proxy-Based Infrastructure — Complete Theory Guide

> **Learning intent:** Understand how advice is matched and invoked through proxies, and why transactions, caching, async, and method security have proxy-boundary constraints.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

AOP separates cross-cutting behavior from business code by placing an interceptor chain around a method invocation. In Spring's common proxy-based model, callers must enter through the proxy for advice to run. The target object alone does not magically carry an interceptor.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Join point, pointcut, advice, aspect:** A join point is an execution point exposed by the AOP model; a pointcut selects matching join points; advice describes behavior before, after, around, or on exceptional completion; an aspect groups pointcuts and advice.
- **Proxy types:** JDK dynamic proxies implement interfaces. Class-based proxies subclass a target type and therefore cannot override final classes or final methods. The chosen proxy mechanism affects type checks and injection assumptions.
- **Around advice:** Around advice controls whether and when the target proceeds, and can transform arguments, return values, or exceptions. It must call `proceed()` exactly as intended; swallowing failures or calling it twice is usually a defect.
- **Advisor ordering:** Multiple advisors form an interceptor chain. Order matters for transactions, security, metrics, retries, and caching because an outer interceptor can observe or alter the behavior of inner ones.
- **Proxy-based annotations:** `@Transactional`, `@Cacheable`, `@Async`, and method security commonly use advisors. Their semantics depend on proxy invocation, configured advisor ordering, and the active execution context.

## 3. Runtime / execution model

At bean post-processing time, Spring discovers eligible advisors, evaluates class/method pointcuts, and creates a JDK interface proxy or class-based proxy. A caller invokes the proxy; interceptors run in order; the invocation proceeds to the target; return values or exceptions flow back through the chain. Self-invocation calls the target directly and bypasses the outer proxy.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
@Aspect
@Component
class TimingAspect {
    private final MeterRegistry registry;

    TimingAspect(MeterRegistry registry) {
        this.registry = registry;
    }

    @Around("execution(public * com.example.application..*(..))")
    Object measure(ProceedingJoinPoint invocation) throws Throwable {
        long started = System.nanoTime();
        try {
            return invocation.proceed();
        } finally {
            long elapsed = System.nanoTime() - started;
            registry.timer("application.method",
                    "method", invocation.getSignature().toShortString())
                .record(elapsed, TimeUnit.NANOSECONDS);
        }
    }
}

@Service
class OrderApplicationService {
    public void placeOrder() { /* business operation */ }
}
```

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Keep aspects narrow and observable: metrics, audit policy, authorization, and transaction boundaries are common candidates. Avoid logging arbitrary arguments or return objects because they may contain secrets or personal data. Use explicit service boundaries rather than a broad pointcut that silently applies to every method.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- Self-invocation bypasses a proxy; extract the advised method to another bean or use an intentional programmatic boundary.
- Final classes/methods can block class-based proxying. Prefer interfaces where useful and verify proxy strategy rather than changing visibility blindly.
- Advice order changes transaction and retry behavior. Document whether a retry repeats inside or outside a transaction.
- A broad pointcut can instrument health checks, framework callbacks, or sensitive methods; use package and annotation boundaries.

## 7. Testing strategy

Test at the boundary where the claim is made. Use a unit test for deterministic business rules; a Spring slice for framework binding/configuration; a full application test for wiring; and real infrastructure (typically Testcontainers or an equivalent controlled environment) when database, broker, or protocol semantics are part of the requirement. Include negative cases and failure paths, not only the happy path.

## 8. Production checklist

- [ ] Configuration is typed, validated, and externalized; secrets are not committed.
- [ ] Timeouts, retries, resource limits, and failure semantics are explicit where relevant.
- [ ] Logs/metrics/traces expose useful behavior without leaking payloads or credentials.
- [ ] Tests cover success, invalid input, missing resources, concurrency/failure, and boundary conditions.
- [ ] Dependency versions follow the repository's [version matrix](../VERSION-MATRIX.md) and official release-train compatibility.
- [ ] The design explains its consistency, idempotency, and recovery guarantees.

## 9. Self-check

Without looking at the code, explain the mental model, draw the execution path, identify two failure modes, and justify one alternative design. Then answer the questions in [answers and explanations](questions/answers-and-explanations.md).
