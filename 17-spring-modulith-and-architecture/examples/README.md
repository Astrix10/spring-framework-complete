# Spring Modulith and Modular Monolith Architecture — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Modularize Order Service

Separate order, inventory, payment, and notification capabilities into packages/modules.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: each module owns its domain model and application services; cross-module calls use explicit interfaces/events. Avoid shared entities and repositories.

## Lab walkthrough 2 — Module verification

Add architecture verification to the test suite and fail on forbidden dependencies/cycles.

**Reference solution**

Reference solution: declare allowed module dependencies and run verification in CI. Add a test that intentionally creates a forbidden dependency to prove the guard fails.

## Lab walkthrough 3 — OrderPlaced event

Publish an event from order placement and consume it in inventory/notification modules.

**Reference solution**

Reference solution: define an immutable event with stable identifiers; listeners are idempotent. For reliable post-commit delivery, use transactional publication/outbox rather than assuming in-memory events survive crashes.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
