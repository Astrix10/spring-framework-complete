# Spring MVC and REST APIs — Complete Theory Guide

> **Learning intent:** Trace a servlet request through Spring MVC and design a stable HTTP contract with safe binding, validation, errors, and tests.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

DispatcherServlet is the front controller. It coordinates handler selection, argument resolution, invocation, return-value handling, conversion, and exception resolution. A controller method is one part of a larger pipeline, not the entire request lifecycle.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Controller and handler mapping:** `@Controller` and `@RestController` declare handler components. Mapping annotations describe path, method, parameters, headers, and media-type constraints.
- **Argument resolution and conversion:** Resolvers obtain method arguments from the request. Message converters handle request/response bodies; conversion services handle many scalar and formatted values.
- **DTO and validation boundary:** Request DTOs should describe client input, not persistence entities. Validate shape and constraints at the boundary, then enforce domain invariants in domain/application logic.
- **REST semantics:** Use resource-oriented URIs, safe/idempotent method semantics, meaningful status codes, conditional requests, and pagination. These semantics shape client retries and caches.
- **Error contract:** ControllerAdvice can centralize exception mapping. ProblemDetail provides a structured problem representation; include stable machine-readable error codes and avoid internal stack traces.

## 3. Runtime / execution model

The servlet container routes the HTTP request to DispatcherServlet. HandlerMappings find a matching handler; a HandlerAdapter invokes it. Argument resolvers bind path/query/header/body values; message converters deserialize JSON. Return-value handlers and converters serialize the result. Exception resolvers and ControllerAdvice translate failures into HTTP responses.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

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

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Return 201 and Location when a resource is created, 202 for accepted asynchronous work, 204 when a successful operation has no body, 404 for missing resources, and 409 for a state conflict. Keep response DTOs stable; never serialize JPA entities directly as an API contract.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- A controller returns an entity and triggers lazy-loading or data leakage. Map to a response DTO inside a deliberate transactional/query boundary.
- A POST is retried after a timeout and creates duplicates. Add an idempotency key or a business uniqueness constraint.
- An exception produces inconsistent error JSON. Centralize mapping and test status, media type, and stable error code.
- A controller test only mocks the method and never tests binding. Use MVC slice tests for JSON, validation, routing, and error handling.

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
