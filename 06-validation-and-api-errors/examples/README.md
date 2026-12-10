# Validation, Binding, and API Error Contracts — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Nested order DTO validation

Add nested OrderLine validation and enforce quantity/line-count limits.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: annotate the collection with `@NotEmpty`, its element type with `@Valid`, and each line with `@NotBlank`/range constraints. Test null, empty, nested invalid, and maximum-size cases.

## Lab walkthrough 2 — Cross-field date validator

Create a class-level constraint for a valid date range.

**Reference solution**

Reference solution: implement annotation + ConstraintValidator, handle null policy explicitly, and test boundary equality, reversed range, and missing dates. Keep timezone decisions outside the validator if they require business context.

## Lab walkthrough 3 — Uniform errors

Convert validation, missing-resource, and state-conflict exceptions into the same envelope/ProblemDetail style.

**Reference solution**

Reference solution: define stable codes and HTTP mapping in ControllerAdvice. Tests assert response fields and verify that internal cause text is not exposed.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
