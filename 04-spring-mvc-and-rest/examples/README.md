# Spring MVC and REST APIs — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Order API solution

Implement POST, GET-by-id, and GET-list endpoints with DTOs and correct status codes.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: thin controller -> application service -> repository; return `201 + Location`, `200`, and `404`. Add tests for valid creation, invalid JSON/body constraints, unknown ID, and duplicate/idempotency behavior.

## Lab walkthrough 2 — ProblemDetail and validation

Map validation and domain errors to one consistent error contract.

**Reference solution**

Reference solution: use ControllerAdvice; include type/title/status/detail/instance and a stable error code. Do not echo rejected secrets or arbitrary invalid input.

## Lab walkthrough 3 — Pagination and filtering

Add bounded page size, sort allowlist, and optional status filter.

**Reference solution**

Reference solution: validate page/size, cap maximum size, whitelist sort fields, return page metadata, and test empty pages and invalid sort values.

## Chapter example

```java
@RestController
@RequestMapping("/api/orders")
class OrderController {
    private final OrderApplicationService service;

    OrderController(OrderApplicationService service) {
        this.service = service;
    }

    @PostMapping
    ResponseEntity<OrderResponse> create(
            @Valid @RequestBody CreateOrderRequest request) {
        OrderResponse created = service.create(request);
        URI location = URI.create("/api/orders/" + created.id());
        return ResponseEntity.created(location).body(created);
    }
}

@RestControllerAdvice
class ApiErrors {
    @ExceptionHandler(OrderNotFoundException.class)
    ProblemDetail notFound(OrderNotFoundException exception) {
        ProblemDetail problem =
            ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        problem.setTitle("Order not found");
        problem.setDetail("The requested order does not exist.");
        problem.setProperty("code", "ORDER_NOT_FOUND");
        return problem;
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
