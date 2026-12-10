# Validation, Binding, and API Error Contracts — Complete Theory Guide

> **Learning intent:** Protect service boundaries with structural validation, domain invariants, normalization, and stable error representations.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

Validation is layered. Transport validation answers whether the incoming representation is structurally acceptable. Domain validation answers whether the requested state transition is legal. Persistence constraints provide a final integrity boundary; none of these layers should be assumed to replace the others.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Bean Validation constraints:** Field/property annotations express shape and range rules; cascaded validation checks nested objects and collections.
- **Custom constraints:** A ConstraintValidator implements a reusable rule. Class-level validators are appropriate for cross-field consistency such as start before end.
- **Validation groups and method validation:** Groups are useful for distinct validation phases but can become difficult to reason about. Method validation applies to method parameters/returns when the proper infrastructure boundary is active.
- **Binding and normalization:** Conversion turns external strings into typed values; normalization (trim, canonicalization) must be explicit and must not silently change business meaning.
- **Problem details:** Expose stable status, title, type, code, and field violations. Never expose exception class names, SQL, stack traces, or raw secret values.

## 3. Runtime / execution model

The MVC argument resolver deserializes the body, applies binding/conversion, then invokes Bean Validation when configured through `@Valid` or `@Validated`. Constraint violations are translated into binding or method-validation exceptions. ControllerAdvice maps those exceptions into an API error contract; domain services must still enforce invariants when called outside HTTP.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
public record CreateOrderRequest(
    @NotBlank String customerId,
    @NotEmpty List<@Valid OrderLineRequest> lines
) {}

public record OrderLineRequest(
    @NotBlank String sku,
    @Min(1) @Max(100) int quantity
) {}

@RestControllerAdvice
class ValidationErrors {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    ProblemDetail invalid(MethodArgumentNotValidException ex) {
        ProblemDetail problem =
            ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problem.setTitle("Request validation failed");
        problem.setProperty("code", "VALIDATION_FAILED");
        problem.setProperty("fieldErrors",
            ex.getBindingResult().getFieldErrors().stream()
              .map(error -> Map.of(
                  "field", error.getField(),
                  "code", error.getCode() == null ? "INVALID" : error.getCode()))
              .toList());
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

Validate size limits before expensive processing, whitelist accepted enum/sort values, and validate nested collections recursively. Keep domain invariants in application/domain logic so non-HTTP entry points cannot bypass them. Normalize only when the normalization rule is part of the contract.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- An attacker submits an enormous list or string. Enforce body-size, collection-size, and field-length limits at multiple layers.
- A custom validator depends on mutable state or a remote API. Keep validators deterministic and fast; remote business checks belong in an application service.
- An error response includes rejected values or internal exception detail. Return field names and safe codes, not raw values or stack traces.
- A domain operation is invoked from a message listener and skips MVC validation. Enforce domain invariants inside the application/domain boundary.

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
