# Spring Data Modules Beyond JPA — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — JPA versus Mongo document modelling

**Problem:** Represent a customer/order read use case in relational and document forms.

**Reference approach:** Reference solution: compare join-heavy transactional updates with aggregate document reads. State the source of truth, consistency, duplicate data, and update fan-out in a short design record.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — Redis cache-aside

**Problem:** Add a cache-aside lookup with TTL and explicit invalidation on update.

**Reference approach:** Reference solution: read cache, load authoritative repository on miss, populate with TTL; on write invalidate or update the cache after commit. Test miss, hit, expiry, update invalidation, and tenant key isolation.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — Search index projection

**Problem:** Build a search document from domain events and query it with filters/pagination.

**Reference approach:** Reference solution: treat the index as a projection, make updates idempotent, handle reindex/backfill, and test that search can temporarily lag the database without violating write correctness.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

```java
@Service
class ProductLookupService {
    private final RedisTemplate<String, ProductSummary> redis;
    private final ProductRepository repository;

    ProductLookupService(
            RedisTemplate<String, ProductSummary> redis,
            ProductRepository repository) {
        this.redis = redis;
        this.repository = repository;
    }

    ProductSummary find(String sku) {
        String key = "product-summary:" + sku;
        ProductSummary cached = redis.opsForValue().get(key);
        if (cached != null) return cached;

        ProductSummary loaded = repository.findSummaryBySku(sku)
            .orElseThrow(ProductNotFoundException::new);
        redis.opsForValue().set(key, loaded, Duration.ofMinutes(10));
        return loaded;
    }
}
```

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
