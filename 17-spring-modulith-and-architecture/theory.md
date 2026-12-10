# Spring Modulith and Modular Monolith Architecture — Complete Theory Guide

> **Learning intent:** Design explicit module boundaries around business capabilities and enforce them before operational complexity forces service extraction.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

A modular monolith is one deployable application with enforceable internal boundaries. It can provide independent team ownership and clean architecture without introducing network failure, distributed transactions, and deployment coordination between every module.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Business modules:** Organize by business capability/aggregate, not only technical layers. Keep internal packages private and expose a small module API.
- **Dependency rules:** A module may depend on another module's named/public interface, not arbitrary internals. Cycles indicate unclear ownership or shared model coupling.
- **Application events:** Publish facts such as OrderPlaced; consumers react without the publisher calling their implementation directly. Events need versioning and idempotent handlers.
- **Module tests and documentation:** Verify module structure in CI, test module interactions, and generate documentation to make dependencies visible.
- **Extraction criteria:** Extract a module when independent scaling, deployment, security, data ownership, or team autonomy justifies network boundaries—not merely because packages are large.

## 3. Runtime / execution model

Spring Modulith identifies application modules from package structure and module metadata. Verification checks allowed dependencies and cycles. Application events allow modules to publish facts without depending directly on every consumer. Event publication registries and transactional event handling help manage reliability, but external delivery still needs durable integration design.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
package com.example.orders;

public interface Orders {
    OrderSummary findById(OrderId id);
}

record OrderPlaced(OrderId orderId, Instant occurredAt) {}

@Service
class PlaceOrder {
    private final ApplicationEventPublisher events;

    PlaceOrder(ApplicationEventPublisher events) {
        this.events = events;
    }

    void place(Order order) {
        order.markPlaced();
        events.publishEvent(new OrderPlaced(order.id(), Instant.now()));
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

Keep aggregate ownership inside the module that controls its invariants. Use explicit interfaces or named interfaces for cross-module calls. Publish domain/application events for decoupled reactions, but define delivery/retry semantics when a reaction must survive process failure.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- A module imports another module's internal repository/entity. Expose a use-case interface or event instead.
- A shared common package becomes a dumping ground. Share only stable, semantically meaningful types; keep module-specific models local.
- Module events are assumed to be durable external events. Clarify whether in-process publication is enough or an outbox is required.
- A microservice is extracted before data ownership is clear. First establish module boundaries and identify the independent consistency/security/scale need.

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
