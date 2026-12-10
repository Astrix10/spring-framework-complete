# Spring AOP and Proxy-Based Infrastructure — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Timing aspect

Measure service-method latency using an around advice and record a bounded-cardinality timer.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: target application service package only; use a stable metric name and avoid method arguments as tags. Test that the target runs once, exceptions still propagate, and the timer is recorded.

## Lab walkthrough 2 — Safe audit aspect

Audit selected state-changing methods while masking sensitive data.

**Reference solution**

Reference solution: define a marker annotation, match only annotated methods, log operation name and correlation ID, and never serialize all method arguments. Test that passwords/tokens are not present in emitted audit text.

## Lab walkthrough 3 — Self-invocation reproduction

Create `outer()` calling `this.inner()` where inner is transactional or measured, then show the advice does not run.

**Reference solution**

Reference solution: move the advised operation to a second Spring bean and invoke that bean through injection. Assert the transaction/advice behavior at the external boundary.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
