# Spring WebFlux and Reactive Programming — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — WebClient downstream call

**Problem:** Replace a synchronous catalog call with WebClient, response mapping, timeout, and bounded retry.

**Reference approach:** Reference solution: return `Mono<CatalogItem>` directly, configure WebClient centrally, classify 5xx/selected network errors as retryable, and preserve cancellation. Tests should verify success, timeout, 404 mapping, and retry exhaustion.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — Backpressure and sequence

**Problem:** Create a Flux pipeline that maps and filters a sequence and verify demand/ordering.

**Reference approach:** Reference solution: test with StepVerifier; avoid collecting an unbounded stream into memory. Add a bounded buffer and a test that proves overflow behavior is deliberate.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — Blocking-boundary diagnosis

**Problem:** Introduce a blocking call and show why it must not run on an event-loop thread.

**Reference approach:** Reference solution: isolate the blocking adapter on boundedElastic with a finite concurrency/queue policy, or replace it with a reactive client. Measure queue and latency impact.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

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

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
