# Spring Modulith and Modular Monolith Architecture — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — Modularize Order Service

**Problem:** Separate order, inventory, payment, and notification capabilities into packages/modules.

**Reference approach:** Reference solution: each module owns its domain model and application services; cross-module calls use explicit interfaces/events. Avoid shared entities and repositories.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — Module verification

**Problem:** Add architecture verification to the test suite and fail on forbidden dependencies/cycles.

**Reference approach:** Reference solution: declare allowed module dependencies and run verification in CI. Add a test that intentionally creates a forbidden dependency to prove the guard fails.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — OrderPlaced event

**Problem:** Publish an event from order placement and consume it in inventory/notification modules.

**Reference approach:** Reference solution: define an immutable event with stable identifiers; listeners are idempotent. For reliable post-commit delivery, use transactional publication/outbox rather than assuming in-memory events survive crashes.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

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

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
