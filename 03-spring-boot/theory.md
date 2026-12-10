# Spring Boot — Complete Theory Guide

> **Learning intent:** Trace application startup, conditional auto-configuration, dependency management, externalized configuration, Actuator, and packaging.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

Boot reduces application assembly work through conventions and conditional infrastructure. It does not make configuration disappear: it evaluates classpath, properties, existing beans, and environment to decide which auto-configurations apply. Good Boot debugging starts by asking why a condition matched or did not match.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Starter and dependency management:** Starters add related libraries; the Boot BOM aligns versions. Avoid independent versions for framework-managed artifacts unless compatibility has been verified.
- **Auto-configuration:** Conditional configuration contributes beans only when classpath, property, resource, or bean conditions match. It is a set of defaults, not unconditional component scanning.
- **Externalized configuration:** Properties may originate from files, environment variables, system properties, command-line arguments, config trees, and other property sources. Precedence determines the effective value.
- **Type-safe configuration:** `@ConfigurationProperties` binds related settings to a typed object. Validation makes invalid deployment configuration fail early and produces clearer startup errors.
- **Actuator and operations:** Health, metrics, and diagnostic endpoints are operational interfaces. Expose only what is required, secure sensitive endpoints, and distinguish liveness from readiness.

## 3. Runtime / execution model

SpringApplication prepares the environment, creates the appropriate ApplicationContext, loads initializers/listeners, registers sources, refreshes the context, and runs runners. Auto-configuration is imported as configuration metadata and activated through conditions such as class presence, missing bean, and property values. Application-defined beans commonly override defaults through missing-bean conditions.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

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

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Use typed configuration for business and infrastructure settings that belong together. Keep secrets outside the repository and use platform secret stores or injected environment/config-tree sources. Enable Actuator endpoints intentionally; a diagnostic endpoint can disclose environment values, configuration, or operational topology.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- An expected bean is absent because a condition did not match. Inspect the condition evaluation report and classpath instead of adding duplicate bean declarations.
- A profile-specific property silently wins over an environment default. Inspect effective property sources and test profile combinations.
- An application starts locally but fails in deployment due to missing required configuration. Validate startup-critical properties and fail fast.
- Health checks report UP while dependencies are unusable. Separate liveness from readiness and define which dependencies gate readiness.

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
