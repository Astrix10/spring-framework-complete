# Prerequisites and the Spring Ecosystem — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — Dependency graph investigation

**Problem:** Create a small Boot application and add web, validation, and data dependencies. Run `mvn dependency:tree`, identify direct and transitive dependencies, and explain which BOM manages them.

**Reference approach:** Commit the POM and a short dependency-tree annotation. Remove one starter and observe compile/runtime changes. The solution is complete when every selected dependency has a purpose.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — HTTP contract exercise

**Problem:** Define an order resource with create, read, update, and delete operations. For each operation record method, URI, request body, status, idempotency, and retry policy.

**Reference approach:** Use a table-driven contract and tests for 201 + Location, 400 validation, 404 missing resource, and 409 state conflict. Do not use 200 for every outcome.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — Plain Spring versus Boot

**Problem:** Create a small ApplicationContext with Java configuration, then compare it with a Boot application using auto-configuration.

**Reference approach:** List which capabilities were explicitly registered in the plain context and which Boot supplies conditionally. Inspect the condition evaluation report; do not describe Boot as a different dependency-injection container.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

```java
<!-- Maven dependency management: a BOM aligns related artifact versions. -->
<dependencyManagement>
  <dependencies>
    <dependency>
      <groupId>org.springframework.boot</groupId>
      <artifactId>spring-boot-dependencies</artifactId>
      <version>4.2.0</version>
      <type>pom</type>
      <scope>import</scope>
    </dependency>
  </dependencies>
</dependencyManagement>

<!-- A starter adds a curated capability; it does not explain every transitive dependency. -->
<dependencies>
  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-webmvc</artifactId>
  </dependency>
</dependencies>

# Inspect what Maven actually resolved:
mvn -q dependency:tree
mvn -q help:effective-pom
```

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
