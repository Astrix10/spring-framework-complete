# Spring Data JPA and Hibernate — Complete Theory Guide

> **Learning intent:** Understand persistence context, entity state, dirty checking, relationships, repository query plans, fetch strategies, locking, and schema evolution.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

JPA is a persistence specification; Hibernate is a common provider; Spring Data JPA supplies repository infrastructure. The persistence context acts as a unit-of-work identity map. A managed entity is tracked, and changes can be synchronized during flush without an explicit repository save call for every mutation.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Entity lifecycle states:** Transient, managed, detached, and removed describe an entity's relationship to a persistence context. Identity is scoped to the context; reloading the same database identity returns the managed instance.
- **Relationship ownership:** The owning side writes the foreign-key/join-table relationship. Cascade controls operation propagation; orphan removal deletes child rows when removed from the parent collection. These are not interchangeable.
- **Fetch strategy and N+1:** Lazy loading defers data access; eager loading does not guarantee one SQL query. Fetch joins, entity graphs, batch fetching, and DTO projections address specific use cases.
- **Flush versus commit:** Flush synchronizes pending changes to SQL; it does not itself commit the database transaction. SQL constraint errors may appear at flush time rather than at the Java setter.
- **Concurrency and migrations:** Optimistic locking with @Version detects conflicting updates. Pessimistic locking reserves database locks. Use versioned migrations rather than relying on schema auto-update in production.

## 3. Runtime / execution model

A repository call runs within a persistence context associated with the EntityManager. Loading an entity places it in managed state. Mutations are detected through dirty checking; flush synchronizes SQL before commit or when required by query/flush mode. Commit finalizes the transaction. Lazy relationships may trigger additional queries while the persistence context is open, which is why fetch planning must be explicit.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
@Entity
@Table(name = "purchase_order")
class PurchaseOrder {
    @Id @GeneratedValue
    private Long id;

    @Version
    private long version;

    @Column(nullable = false)
    private String status;

    protected PurchaseOrder() {}

    public void markPaid() {
        if (!"PENDING".equals(status)) {
            throw new IllegalStateException("order is not pending");
        }
        status = "PAID";
    }
}

@Service
class OrderPaymentService {
    private final PurchaseOrderRepository repository;

    OrderPaymentService(PurchaseOrderRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void markPaid(long id) {
        PurchaseOrder order = repository.findById(id).orElseThrow();
        order.markPaid(); // dirty checking persists this change at flush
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

Use DTO projections or fetch plans that match each read use case. Do not serialize entities directly across API boundaries. Keep transactions bounded; initialize required relationships inside the service/query boundary. Design indexes from observed queries and validate plans with EXPLAIN.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- N+1 creates one additional query per parent/child access. Capture SQL/query counts, then use a fetch join/entity graph or batch fetch for the use case.
- LazyInitializationException means data was accessed outside an open persistence context. Define the needed read model at the service boundary; do not reflexively enable Open Session in View.
- Lost update occurs when concurrent writes overwrite each other. Add @Version and handle optimistic-lock exceptions or use deliberate pessimistic locking.
- Cascade ALL can delete records unexpectedly. Define aggregate ownership and cascade only operations that match lifecycle ownership.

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
