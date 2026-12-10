# Observability, Resilience, and Operations — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — Business and technical metrics

**Problem:** Add endpoint latency, outcome count, and bounded business metric tags.

**Reference approach:** Reference solution: record timer around the operation, increment counters by bounded outcome type, and avoid order/customer IDs as tags. Assert meter names/tags in tests.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — Trace propagation

**Problem:** Send an HTTP request to a second service and publish a message while preserving trace context.

**Reference approach:** Reference solution: use supported Micrometer/OpenTelemetry instrumentation and message-header propagation. Verify spans share trace ID while using distinct span IDs.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — Resilience experiment

**Problem:** Simulate slow and failing downstream behavior and compare timeout/retry/circuit breaker.

**Reference approach:** Reference solution: set a request deadline, cap retries with jitter, isolate concurrency, and observe latency/error/retry/breaker state. Document what fallback means to the user.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

```java
@RestController
class InventoryController {
    private final Counter reservations;
    private final Timer duration;

    InventoryController(MeterRegistry registry) {
        this.reservations = registry.counter("inventory.reservations");
        this.duration = registry.timer("inventory.reservation.duration");
    }

    @PostMapping("/reservations")
    void reserve() {
        duration.record(() -> {
            // Execute bounded reservation work.
            reservations.increment();
        });
    }
}
```

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
