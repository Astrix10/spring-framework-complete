# Validation, Binding, and API Error Contracts — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — Nested order DTO validation

**Problem:** Add nested OrderLine validation and enforce quantity/line-count limits.

**Reference approach:** Reference solution: annotate the collection with `@NotEmpty`, its element type with `@Valid`, and each line with `@NotBlank`/range constraints. Test null, empty, nested invalid, and maximum-size cases.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — Cross-field date validator

**Problem:** Create a class-level constraint for a valid date range.

**Reference approach:** Reference solution: implement annotation + ConstraintValidator, handle null policy explicitly, and test boundary equality, reversed range, and missing dates. Keep timezone decisions outside the validator if they require business context.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — Uniform errors

**Problem:** Convert validation, missing-resource, and state-conflict exceptions into the same envelope/ProblemDetail style.

**Reference approach:** Reference solution: define stable codes and HTTP mapping in ControllerAdvice. Tests assert response fields and verify that internal cause text is not exposed.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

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

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
