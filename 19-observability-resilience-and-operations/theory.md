# Observability, Resilience, and Operations — Complete Theory Guide

> **Learning intent:** Instrument services with actionable telemetry and use resilience patterns without masking failure or multiplying load.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

Logs explain events, metrics quantify aggregate behavior, and traces connect work across boundaries. Together they let operators move from symptom to cause. Resilience patterns should preserve an explicit error budget and degraded-mode contract rather than silently hiding outages.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Metrics:** Use low-cardinality labels, histograms for latency distributions, and business metrics for important outcomes. Never put user IDs/order IDs into metric tags.
- **Tracing:** Trace/span IDs show causal paths across services. Propagate context through HTTP and messaging boundaries.
- **Structured logging:** Emit timestamp, severity, service, trace/correlation ID, and safe business identifiers. Redact secrets/PII and avoid logging whole payloads.
- **Health and graceful shutdown:** Separate liveness, readiness, and startup probes. Stop accepting new work and allow in-flight requests/messages to finish within a bounded grace period.
- **SLO and incident response:** Define latency/availability/throughput SLIs and alert on user-impacting symptoms, not every internal fluctuation.

## 3. Runtime / execution model

Spring Boot Actuator exposes operational endpoints; Micrometer Observation/metrics records timers, counters, gauges, and traces. Context propagation carries trace/correlation identifiers across supported boundaries. Resilience policies wrap downstream calls with timeouts, retries, circuit breakers, bulkheads, and rate limits; dashboards and alerts compare signals against SLOs.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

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

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Instrument outcomes that operators and product owners care about. Keep metric labels bounded; use logs/traces for high-cardinality detail. Set timeouts first, then retry only safe transient failures. Design dashboards and runbooks before a production launch.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- High-cardinality metrics create cost and memory issues. Avoid identifiers and unbounded label values.
- A readiness probe depends on every optional downstream and removes all instances during a minor outage. Define readiness according to whether the instance can safely serve core traffic.
- Retries mask latency and amplify load. Set budgets and alert on retry rates, not just final success.
- A trace disappears at a message boundary. Propagate trace context in message headers and test consumer instrumentation.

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
