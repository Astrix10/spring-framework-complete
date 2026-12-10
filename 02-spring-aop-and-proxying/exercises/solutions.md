# Spring AOP and Proxy-Based Infrastructure — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — Timing aspect

**Problem:** Measure service-method latency using an around advice and record a bounded-cardinality timer.

**Reference approach:** Reference solution: target application service package only; use a stable metric name and avoid method arguments as tags. Test that the target runs once, exceptions still propagate, and the timer is recorded.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — Safe audit aspect

**Problem:** Audit selected state-changing methods while masking sensitive data.

**Reference approach:** Reference solution: define a marker annotation, match only annotated methods, log operation name and correlation ID, and never serialize all method arguments. Test that passwords/tokens are not present in emitted audit text.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — Self-invocation reproduction

**Problem:** Create `outer()` calling `this.inner()` where inner is transactional or measured, then show the advice does not run.

**Reference approach:** Reference solution: move the advised operation to a second Spring bean and invoke that bean through injection. Assert the transaction/advice behavior at the external boundary.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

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

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
