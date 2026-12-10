# Spring Data Modules Beyond JPA — Complete Theory Guide

> **Learning intent:** Choose persistence technologies from access patterns and consistency requirements rather than expecting every store to behave like a relational ORM.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

Spring Data provides familiar repository concepts, but the store defines the data model and guarantees. A MongoDB document, Redis key, Elasticsearch index, Cassandra partition, Neo4j graph, and R2DBC row do not have identical transaction, query, or consistency behavior.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Repository abstraction:** CrudRepository and PagingAndSortingRepository patterns improve consistency of application-facing code, but do not make different stores interchangeable.
- **MongoDB:** Model documents around aggregate access patterns; use indexes and aggregation pipelines. Multi-document transactions have operational prerequisites and cost.
- **Redis:** Design stable key namespaces, serialization, TTL, eviction, and invalidation. A cache is not automatically the source of truth.
- **Elasticsearch:** Treat search indexes as derived data with refresh/consistency lag. Design analyzers, mappings, pagination, and reindexing strategy.
- **Cassandra, Neo4j, and R2DBC:** Cassandra is query/partition-model driven; Neo4j models relationships; R2DBC provides reactive relational access. Choose based on workload and operational expertise.

## 3. Runtime / execution model

Spring Data Commons contributes repository discovery, mapping conventions, paging/sorting abstractions, and auditing integration. Each module supplies store-specific converters, templates, query derivation, and repository implementations. At runtime the repository proxy translates method calls into the selected store's operation model; query capabilities and transaction semantics remain store-specific.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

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

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Use JPA for relational aggregate persistence, MongoDB when document-oriented access is dominant, Redis for low-latency ephemeral/cache structures, Elasticsearch for search, Cassandra for high-scale partition-oriented writes, Neo4j for graph traversals, and R2DBC when reactive relational access is genuinely needed. Validate consistency, failover, backups, and team operational skill before choosing.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- A cache key omits tenant or locale and leaks data across contexts. Include all data-isolation dimensions in keys and enforce authorization independently.
- A Redis cache entry remains stale after an update. Define invalidation/update strategy and TTL; test concurrent update/read behavior.
- Elasticsearch results lag behind the write model. Communicate eventual consistency and provide a read-after-write strategy if required.
- A repository method assumes an unsupported join/query pattern. Use the store's native query/template and document the access pattern.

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
