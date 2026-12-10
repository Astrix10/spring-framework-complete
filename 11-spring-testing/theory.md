# Testing Spring Applications — Complete Theory Guide

> **Learning intent:** Choose the smallest test boundary that proves a behavior, then use integration/contract/container tests for real infrastructure semantics.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

A test is useful when its scope matches the claim it makes. A mocked repository test proves service logic against a fake contract; it does not prove JPA mappings. A slice test proves selected Spring infrastructure; it does not prove production database behavior. A container-backed test is appropriate when the real engine matters.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Unit tests:** Test pure domain/application logic quickly with fakes or mocks. Prefer state/behavior assertions over implementation-detail verification.
- **Slice tests:** Use WebMvcTest, DataJpaTest, JsonTest, or other slices to load only relevant infrastructure. Explicitly provide or mock collaborators.
- **Integration tests:** Use SpringBootTest when multiple layers or configuration wiring are the behavior under test. Avoid starting the entire context for every small rule.
- **Containers and contracts:** Testcontainers verifies real database/broker behavior; contract tests verify provider/consumer assumptions without requiring every consumer in one end-to-end environment.
- **Reliability of tests:** Control time, randomness, asynchronous waits, external calls, and data cleanup. Flaky tests often reveal hidden coupling or nondeterminism.

## 3. Runtime / execution model

JUnit discovers and runs tests; Spring TestContext manages application contexts and caches them based on configuration. Boot test slices create focused contexts with selected auto-configuration. MockMvc exercises MVC dispatch without a live server. Testcontainers provisions real dependencies in disposable containers; contract tests verify compatibility between independently deployed services.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
@WebMvcTest(OrderController.class)
class OrderControllerTests {
    @Autowired MockMvc mvc;
    @MockitoBean OrderApplicationService service;

    @Test
    void returnsCreatedAndLocation() throws Exception {
        given(service.create(any()))
            .willReturn(new OrderResponse(42L, "PENDING"));

        mvc.perform(post("/api/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"customerId":"C-1","lines":[{"sku":"SKU-1","quantity":1}]}
                    """))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "/api/orders/42"));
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

Use unit tests for rules, slice tests for framework boundaries, full context tests for wiring, Testcontainers for real database/broker semantics, and contract tests for service compatibility. Keep most tests fast but do not replace infrastructure tests with H2 or mocks when the real behavior is the subject.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- A test only asserts that a mock was called, not the observable contract. Assert returned state, HTTP response, or persisted effects.
- A full Boot context makes a tiny test slow and brittle. Use a slice or unit test when full wiring is not required.
- A test passes against H2 but fails on PostgreSQL. Use Testcontainers with the production database engine for dialect/locking/index behavior.
- Async tests sleep for arbitrary durations. Use eventual assertions with bounded deadlines or controllable schedulers/clocks.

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
