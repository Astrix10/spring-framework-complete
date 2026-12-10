# Performance, Security, and Production Design — Complete Theory Guide

> **Learning intent:** Measure bottlenecks, tune resource pools and data access, and review production risk using evidence and explicit budgets.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

Performance tuning without measurement is guesswork. Security hardening without threat modeling is checklist theater. A production design must balance latency, throughput, correctness, resource limits, attack surface, recovery, and operating cost.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **JVM profiling:** Use JFR, heap/thread dumps, allocation profiles, and GC metrics to determine whether CPU, memory, lock contention, or blocking dominates.
- **Database and ORM tuning:** Capture SQL, query plans, row counts, indexes, pagination, and connection wait time before changing mapping/fetch behavior.
- **Pool sizing and concurrency:** A connection pool is a finite resource. More connections may increase contention rather than throughput; size from database capacity and measured concurrent transaction time.
- **Caching:** Cache-aside, TTL, invalidation, stampede prevention, stale reads, and tenant-safe keys are correctness decisions as much as performance decisions.
- **Threat modeling:** Identify assets, entry points, trust boundaries, attacker goals, mitigations, secrets, dependency risks, SSRF, injection, and data exposure.

## 3. Runtime / execution model

A request consumes a budget across CPU, heap, threads, database connections, locks, network calls, and downstream queues. Profiling identifies the dominant bottleneck. Capacity models relate concurrency and service time to required resources. Security review maps assets, trust boundaries, threats, controls, and detection/response.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
// A bounded executor prevents unbounded queue growth.
@Bean
ThreadPoolTaskExecutor reportExecutor() {
    var executor = new ThreadPoolTaskExecutor();
    executor.setCorePoolSize(4);
    executor.setMaxPoolSize(8);
    executor.setQueueCapacity(200);
    executor.setThreadNamePrefix("report-");
    executor.setRejectedExecutionHandler(
        new ThreadPoolExecutor.CallerRunsPolicy());
    executor.initialize();
    return executor;
}

// For SQL, inspect the plan before adding an index:
// EXPLAIN (ANALYZE, BUFFERS) SELECT ...
```

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Tune one variable at a time against a repeatable workload and compare p50/p95/p99 latency, throughput, error rate, CPU, memory, and resource waits. Keep pools bounded and model queue behavior. Review the API for SSRF, injection, broken authorization, excessive payloads, secrets exposure, and dependency vulnerabilities.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- Increasing pool size worsens database contention and p99. Measure DB saturation and connection wait before raising max connections.
- An unbounded executor queue hides overload until memory exhaustion. Bound queues and define rejection/backpressure behavior.
- Cache stampede sends many simultaneous misses to the database. Use request coalescing, locks, stale-while-revalidate, or probabilistic refresh as appropriate.
- A URL-fetch feature allows SSRF to metadata/private ranges. Validate destinations, resolve and re-check IPs, block internal ranges, and control redirects/DNS rebinding.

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
