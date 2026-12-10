# Spring Boot — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Typed configuration and validation

Create a validated `orders.*` properties record and inject it into a policy bean.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: use configuration-properties binding and Jakarta validation; provide one valid test configuration and one invalid missing/negative-value configuration. Assert startup rejects invalid values.

## Lab walkthrough 2 — Conditional bean override

Create a default clock/strategy bean with a missing-bean condition and supply a test-specific override.

**Reference solution**

Reference solution: the auto-configured default should back off when an application bean exists. Verify the selected implementation in a context test.

## Lab walkthrough 3 — Actuator safety

Expose health and metrics while keeping environment/configuration diagnostics protected.

**Reference solution**

Reference solution: allow required health/readiness paths, authenticate or disable sensitive endpoints, and add a test that unauthorized callers cannot read environment/config properties.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
