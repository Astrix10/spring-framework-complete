# Deployment, Cloud-Native Spring, and Native Images — Complete Theory Guide

> **Learning intent:** Package and operate Spring applications with reproducible images, external configuration, health probes, safe rollouts, and measured AOT/native trade-offs.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

A successful build is not a successful deployment. Runtime configuration, secrets, file-system permissions, network policy, resource requests, health probes, startup time, and rollout strategy determine whether the application behaves safely in its target environment.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Layered images and buildpacks:** Build reproducible, minimal images with non-root runtime, deterministic layers, and scanned base images.
- **Kubernetes workloads:** Deployment controls replicas/rollout; Service provides stable networking; ConfigMap/Secret inject config; probes and resource limits control health and scheduling.
- **Configuration and secrets:** Use platform secret stores/rotation and never bake credentials into image layers or source control.
- **AOT and native image:** AOT generates metadata/optimized configuration; native image compiles ahead of time and may require explicit hints for reflection, proxies, resources, and serialization.
- **Delivery strategy:** Rolling, blue/green, and canary strategies trade rollout speed, capacity, and blast radius. Rollback must be operationally tested.

## 3. Runtime / execution model

CI compiles/tests/packages the application and builds an OCI image. The deployment platform schedules pods/containers, injects configuration/secrets, routes traffic through services/ingress, and evaluates startup/readiness/liveness probes. A rollout replaces instances gradually; graceful shutdown stops new work and drains in-flight requests. Native images add ahead-of-time analysis and runtime hints for dynamic features.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
# Dockerfile (illustrative layered runtime image)
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --system --uid 10001 app
COPY target/order-service.jar app.jar
USER 10001
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "/app/app.jar"]

# Deployment health probes (excerpt)
readinessProbe:
  httpGet:
    path: /actuator/health/readiness
    port: 8080
livenessProbe:
  httpGet:
    path: /actuator/health/liveness
    port: 8080
```

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Choose JVM or native deployment from measured startup, memory, throughput, and build-time constraints. Use non-root images and minimal privileges. Keep secrets external and configure resource requests/limits using load measurements, not guesses.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- A container runs as root and has broad filesystem access. Use a dedicated non-root user and read-only filesystem where possible.
- Readiness becomes true before critical initialization completes. Gate readiness on required startup work and test rollout behavior.
- A new deployment is healthy but schema migration is incompatible with old instances. Use expand/contract migrations and backward-compatible rolling changes.
- Native image misses reflective resources. Add runtime hints and native integration tests for the exact dynamic paths.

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
