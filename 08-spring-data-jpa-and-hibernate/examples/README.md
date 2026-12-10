# Spring Data JPA and Hibernate — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Order and line relationships

Model an order with order lines and a customer using explicit ownership and orphan semantics.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: `@ManyToOne` owns the foreign key; `@OneToMany(mappedBy=...)` is inverse. Add helper methods that maintain both sides. Test persisted relationships and orphan-removal behavior.

## Lab walkthrough 2 — N+1 diagnosis

Load a page of orders and access each customer's data; count SQL statements and repair the N+1.

**Reference solution**

Reference solution: reproduce with SQL statistics/query logging. For one read model use a DTO projection; for an aggregate use an entity graph or fetch join. Assert query count, not only response content.

## Lab walkthrough 3 — Optimistic locking and migrations

Add @Version and a Flyway migration; simulate concurrent updates.

**Reference solution**

Reference solution: two transactions read the same version, one commits, and the second receives an optimistic-lock failure. Verify migration creates the version column and production schema is not mutated automatically.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
