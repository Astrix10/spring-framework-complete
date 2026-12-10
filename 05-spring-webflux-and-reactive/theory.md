# Spring WebFlux and Reactive Programming — Complete Theory Guide

> **Learning intent:** Understand reactive streams, Reactor composition, non-blocking execution, backpressure, cancellation, and when WebFlux is justified.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

Reactive programming models asynchronous sequences and flow control. A `Mono<T>` represents zero or one value and a `Flux<T>` represents zero to many values, but neither performs work until subscribed. Non-blocking behavior depends on every downstream component; wrapping blocking JDBC in a reactive type does not make it non-blocking.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Reactive Streams contract:** Publisher, Subscriber, Subscription, and demand establish asynchronous sequence flow and backpressure.
- **Mono and Flux:** Mono expresses zero/one result; Flux expresses a sequence. Operators compose transformations and errors; assembly is not execution.
- **Schedulers and blocking:** Schedulers provide execution strategies. Use bounded elastic for unavoidable blocking calls with strict limits, not as a universal fix. Prefer reactive drivers for end-to-end non-blocking data access.
- **WebClient resilience:** Set connection/response timeouts, classify retryable errors, apply bounded retry with backoff/jitter, and propagate cancellation.
- **Testing:** StepVerifier subscribes to a publisher and verifies elements, completion, errors, and timing without needing a real HTTP server.

## 3. Runtime / execution model

A WebFlux request is dispatched through DispatcherHandler. Reactive handlers return Publisher values; the runtime subscribes and writes signals as they arrive. Reactor operators build a pipeline; subscription initiates it, demand controls emission, cancellation stops downstream interest, and scheduler boundaries determine where work runs. Event-loop threads must not be blocked by long blocking operations.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
@RestController
@RequestMapping("/api/recommendations")
class RecommendationController {
    private final WebClient catalog;

    RecommendationController(WebClient.Builder builder) {
        this.catalog = builder.baseUrl("http://catalog").build();
    }

    @GetMapping("/{id}")
    Mono<CatalogItem> get(@PathVariable String id) {
        return catalog.get()
            .uri("/items/{id}", id)
            .retrieve()
            .bodyToMono(CatalogItem.class)
            .timeout(Duration.ofSeconds(2));
    }
}

@Test
void emitsExpectedValue() {
    Mono<String> publisher = Mono.just("ready");
    StepVerifier.create(publisher)
        .expectNext("ready")
        .verifyComplete();
}
```

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Choose WebFlux when concurrency, streaming, and end-to-end non-blocking dependencies provide measurable benefit. Choose MVC for conventional request/response applications backed by blocking JDBC and synchronous libraries. Avoid mixing blocking calls into event-loop execution.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- Calling block() in a reactive request path can deadlock or stall event loops. Keep composition reactive and use a controlled scheduler only for unavoidable blocking APIs.
- Retrying every error can amplify an outage. Retry only classified transient failures, cap attempts, use backoff/jitter, and respect an overall deadline.
- An unbounded Flux can overwhelm downstream consumers. Apply backpressure-aware operators and bounded buffers.
- Context stored in ThreadLocal may be lost across scheduler switches. Use Reactor Context or supported context-propagation mechanisms.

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
