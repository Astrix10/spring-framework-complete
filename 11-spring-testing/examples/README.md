# Testing Spring Applications — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — MVC slice test suite

Test success, validation error, and not-found outcomes for OrderController.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: load WebMvcTest, provide service mock, send real JSON through MockMvc, assert status/headers/body, and ensure invalid DTOs do not invoke the service.

## Lab walkthrough 2 — PostgreSQL repository test

Run repository behavior against Testcontainers PostgreSQL.

**Reference solution**

Reference solution: use DataJpaTest with dynamic container properties, apply migrations, persist/query entities, and verify constraints/locking with the actual engine.

## Lab walkthrough 3 — Security test matrix

Test anonymous, authenticated reader, and administrator access for each endpoint.

**Reference solution**

Reference solution: parameterize principal/authority cases with Spring Security test helpers; assert both HTTP response and service invocation/no-invocation.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
