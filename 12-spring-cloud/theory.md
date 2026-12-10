# Spring Cloud and Distributed Systems — Complete Theory Guide

> **Learning intent:** Design for partial failure, service discovery, centralized configuration, gateway routing, resilience, and independently deployed contracts.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

A distributed system is not a local method call with a URL instead. Networks fail, latency varies, instances come and go, configuration can drift, and a timeout leaves the caller uncertain whether the operation completed. Resilience patterns control failure propagation; they do not create correctness by themselves.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Release train compatibility:** Spring Cloud is released as a coordinated train. Align its BOM with a supported Boot line; do not mix arbitrary versions.
- **Discovery and load balancing:** Discovery returns service instances; LoadBalancer selects one. Kubernetes-native DNS/service discovery may be preferable where the platform already supplies it.
- **Gateway:** Gateway centralizes routing, cross-cutting filters, rate limits, and edge policy. It should not become a dumping ground for business logic.
- **Timeout, retry, circuit breaker:** A timeout limits latency; retry attempts recovery; circuit breaker suppresses repeated calls to a failing dependency; bulkhead limits resource isolation.
- **Contracts and messaging:** Cloud Contract validates service API expectations; Cloud Stream abstracts binder-oriented messaging but delivery semantics still depend on the broker.

## 3. Runtime / execution model

A caller resolves a logical service name to an instance through a discovery/load-balancing layer, sends a request through a gateway or client, and observes a network result. Timeouts bound waiting; retries repeat selected operations; circuit breakers stop calls when failure thresholds are exceeded; bulkheads isolate resource pools. Config clients retrieve versioned configuration, and contracts test producer/consumer assumptions.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
@Bean
Customizer<Resilience4JCircuitBreakerFactory> orderBreaker() {
    return factory -> factory.configure(builder ->
        builder
            .timeLimiterConfig(TimeLimiterConfig.custom()
                .timeoutDuration(Duration.ofSeconds(2)).build())
            .circuitBreakerConfig(CircuitBreakerConfig.custom()
                .failureRateThreshold(50)
                .slidingWindowSize(20)
                .waitDurationInOpenState(Duration.ofSeconds(10))
                .build()),
        "inventory");
}

@Service
class InventoryClient {
    private final RestClient client;
    private final CircuitBreakerFactory<?, ?> breakers;

    InventoryClient(RestClient.Builder builder,
                    CircuitBreakerFactory<?, ?> breakers) {
        this.client = builder.baseUrl("http://inventory").build();
        this.breakers = breakers;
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

Set an end-to-end deadline and allocate smaller per-hop timeouts. Retry only idempotent or explicitly deduplicated operations. Add jitter and retry budgets so replicas do not synchronize. Prefer platform-native discovery when the deployment platform already provides robust service DNS.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- Retry storms multiply load during an outage. Cap retries, use jitter, exponential backoff, and a global request deadline.
- A circuit breaker fallback returns fake success and hides data loss. Fallbacks must have explicit degraded semantics and be observable.
- Central configuration changes unexpectedly across instances. Version configuration, use gradual rollout, and record effective config without exposing secrets.
- A gateway becomes a single bottleneck. Scale it, monitor queue/latency, and keep business logic in domain services.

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
