# Spring Interview Preparation and System Design — Complete Theory Guide

> **Learning intent:** Turn framework knowledge into clear explanations, debugging narratives, implementation choices, and defensible architecture trade-offs.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

Strong interview answers connect definition, mechanism, concrete example, failure mode, and trade-off. System design is not a list of fashionable components; it begins with requirements, constraints, data ownership, consistency, traffic, and failure handling.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Core Spring explanation:** Explain IoC, lifecycle, scopes, AOP proxy, Boot auto-configuration, and configuration precedence with execution flow.
- **API and data design:** Explain DTO boundaries, validation, ProblemDetail, transaction scope, JPA persistence context, N+1, indexes, and optimistic locking.
- **Security and distributed systems:** Explain filter chain, JWT validation, authorization, retry/idempotency, circuit breakers, outbox, saga, and eventual consistency.
- **Debugging method:** Reproduce, scope, gather evidence, trace boundary, form hypothesis, test fix, add regression coverage, and explain operational detection.
- **System design narrative:** State assumptions, draw high-level architecture, detail data model/API, identify consistency and failure handling, then discuss scaling/security/observability and trade-offs.

## 3. Runtime / execution model

Clarify functional and non-functional requirements, estimate scale, define API/data contracts, assign ownership, choose synchronous versus asynchronous boundaries, and map critical failure paths. For a Spring service, trace an inbound request through security, MVC, application service, transaction, persistence, and event publication. Use diagrams to expose dependencies and consistency boundaries.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
// A concise interview answer structure:
record AnswerOutline(
    String definition,
    String mechanism,
    String example,
    String failureMode,
    String tradeOff
) {}

// Example: placing an order
// API -> Security -> OrderController -> OrderService (@Transactional)
// -> OrderRepository + OutboxRepository -> commit
// -> Outbox relay -> broker -> Inventory/Payment consumers
```

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Answer the question asked before expanding. Use one consistent example (an order flow) to connect container, web, persistence, messaging, and observability. When uncertain, state assumptions and distinguish framework guarantees from application guarantees.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- Listing annotations without explaining runtime behavior signals memorization. Trace the actual call/lifecycle sequence.
- Saying exactly once without naming the transaction boundary overclaims correctness. Explain broker offset, DB commit, and deduplication separately.
- Drawing microservices before clarifying data ownership creates distributed coupling. Start with capabilities and consistency constraints.
- Overexplaining before answering obscures the point. Lead with a direct answer, then mechanism, example, and trade-off.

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
