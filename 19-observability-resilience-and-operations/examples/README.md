# Observability, Resilience, and Operations — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Business and technical metrics

Add endpoint latency, outcome count, and bounded business metric tags.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: record timer around the operation, increment counters by bounded outcome type, and avoid order/customer IDs as tags. Assert meter names/tags in tests.

## Lab walkthrough 2 — Trace propagation

Send an HTTP request to a second service and publish a message while preserving trace context.

**Reference solution**

Reference solution: use supported Micrometer/OpenTelemetry instrumentation and message-header propagation. Verify spans share trace ID while using distinct span IDs.

## Lab walkthrough 3 — Resilience experiment

Simulate slow and failing downstream behavior and compare timeout/retry/circuit breaker.

**Reference solution**

Reference solution: set a request deadline, cap retries with jitter, isolate concurrency, and observe latency/error/retry/breaker state. Document what fallback means to the user.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
