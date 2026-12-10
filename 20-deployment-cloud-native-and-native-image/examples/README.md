# Deployment, Cloud-Native Spring, and Native Images — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Containerize Order Service

Build a non-root image and run it with external config and restricted filesystem.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: copy only the packaged artifact, run with non-root UID, expose only required port, set JVM memory from container limits, and scan image. Test startup and graceful termination.

## Lab walkthrough 2 — Kubernetes deployment

Deploy with readiness/liveness/startup probes, resource requests/limits, and secret/config injection.

**Reference solution**

Reference solution: separate ConfigMap from Secret, mount/inject runtime values, configure rolling update and termination grace, then test pod replacement and rollback.

## Lab walkthrough 3 — AOT/native comparison

Build JVM and native variants and compare startup, memory, build time, and throughput.

**Reference solution**

Reference solution: record reproducible test workload and resource limits; add hints for reflective access; do not declare native faster without measurement.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
