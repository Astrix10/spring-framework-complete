# Deployment, Cloud-Native Spring, and Native Images — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — Containerize Order Service

**Problem:** Build a non-root image and run it with external config and restricted filesystem.

**Reference approach:** Reference solution: copy only the packaged artifact, run with non-root UID, expose only required port, set JVM memory from container limits, and scan image. Test startup and graceful termination.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — Kubernetes deployment

**Problem:** Deploy with readiness/liveness/startup probes, resource requests/limits, and secret/config injection.

**Reference approach:** Reference solution: separate ConfigMap from Secret, mount/inject runtime values, configure rolling update and termination grace, then test pod replacement and rollback.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — AOT/native comparison

**Problem:** Build JVM and native variants and compare startup, memory, build time, and throughput.

**Reference approach:** Reference solution: record reproducible test workload and resource limits; add hints for reflective access; do not declare native faster without measurement.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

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

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
