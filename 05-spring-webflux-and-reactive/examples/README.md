# Spring WebFlux and Reactive Programming — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — WebClient downstream call

Replace a synchronous catalog call with WebClient, response mapping, timeout, and bounded retry.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: return `Mono<CatalogItem>` directly, configure WebClient centrally, classify 5xx/selected network errors as retryable, and preserve cancellation. Tests should verify success, timeout, 404 mapping, and retry exhaustion.

## Lab walkthrough 2 — Backpressure and sequence

Create a Flux pipeline that maps and filters a sequence and verify demand/ordering.

**Reference solution**

Reference solution: test with StepVerifier; avoid collecting an unbounded stream into memory. Add a bounded buffer and a test that proves overflow behavior is deliberate.

## Lab walkthrough 3 — Blocking-boundary diagnosis

Introduce a blocking call and show why it must not run on an event-loop thread.

**Reference solution**

Reference solution: isolate the blocking adapter on boundedElastic with a finite concurrency/queue policy, or replace it with a reactive client. Measure queue and latency impact.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
