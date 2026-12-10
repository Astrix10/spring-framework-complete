# Spring Data Modules Beyond JPA — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — JPA versus Mongo document modelling

Represent a customer/order read use case in relational and document forms.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: compare join-heavy transactional updates with aggregate document reads. State the source of truth, consistency, duplicate data, and update fan-out in a short design record.

## Lab walkthrough 2 — Redis cache-aside

Add a cache-aside lookup with TTL and explicit invalidation on update.

**Reference solution**

Reference solution: read cache, load authoritative repository on miss, populate with TTL; on write invalidate or update the cache after commit. Test miss, hit, expiry, update invalidation, and tenant key isolation.

## Lab walkthrough 3 — Search index projection

Build a search document from domain events and query it with filters/pagination.

**Reference solution**

Reference solution: treat the index as a projection, make updates idempotent, handle reindex/backfill, and test that search can temporarily lag the database without violating write correctness.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
