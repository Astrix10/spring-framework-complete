# Testing Spring Applications — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — MVC slice test suite

**Problem:** Test success, validation error, and not-found outcomes for OrderController.

**Reference approach:** Reference solution: load WebMvcTest, provide service mock, send real JSON through MockMvc, assert status/headers/body, and ensure invalid DTOs do not invoke the service.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — PostgreSQL repository test

**Problem:** Run repository behavior against Testcontainers PostgreSQL.

**Reference approach:** Reference solution: use DataJpaTest with dynamic container properties, apply migrations, persist/query entities, and verify constraints/locking with the actual engine.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — Security test matrix

**Problem:** Test anonymous, authenticated reader, and administrator access for each endpoint.

**Reference approach:** Reference solution: parameterize principal/authority cases with Spring Security test helpers; assert both HTTP response and service invocation/no-invocation.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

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

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
