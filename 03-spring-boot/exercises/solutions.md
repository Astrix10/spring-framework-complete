# Spring Boot — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — Typed configuration and validation

**Problem:** Create a validated `orders.*` properties record and inject it into a policy bean.

**Reference approach:** Reference solution: use configuration-properties binding and Jakarta validation; provide one valid test configuration and one invalid missing/negative-value configuration. Assert startup rejects invalid values.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — Conditional bean override

**Problem:** Create a default clock/strategy bean with a missing-bean condition and supply a test-specific override.

**Reference approach:** Reference solution: the auto-configured default should back off when an application bean exists. Verify the selected implementation in a context test.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — Actuator safety

**Problem:** Expose health and metrics while keeping environment/configuration diagnostics protected.

**Reference approach:** Reference solution: allow required health/readiness paths, authenticate or disable sensitive endpoints, and add a test that unauthorized callers cannot read environment/config properties.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

```java
@ConfigurationProperties(prefix = "orders")
@Validated
public record OrderProperties(
    @NotNull Duration reservationTimeout,
    @Min(1) int maxItems
) {}

@Configuration
@EnableConfigurationProperties(OrderProperties.class)
class OrderConfiguration {
    @Bean
    ReservationPolicy reservationPolicy(OrderProperties properties) {
        return new ReservationPolicy(
            properties.reservationTimeout(), properties.maxItems());
    }
}

# application.yml
orders:
  reservation-timeout: 5s
  max-items: 25
```

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
