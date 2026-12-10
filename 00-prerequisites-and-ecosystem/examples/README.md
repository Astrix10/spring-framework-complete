# Prerequisites and the Spring Ecosystem — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Dependency graph investigation

Create a small Boot application and add web, validation, and data dependencies. Run `mvn dependency:tree`, identify direct and transitive dependencies, and explain which BOM manages them.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Commit the POM and a short dependency-tree annotation. Remove one starter and observe compile/runtime changes. The solution is complete when every selected dependency has a purpose.

## Lab walkthrough 2 — HTTP contract exercise

Define an order resource with create, read, update, and delete operations. For each operation record method, URI, request body, status, idempotency, and retry policy.

**Reference solution**

Use a table-driven contract and tests for 201 + Location, 400 validation, 404 missing resource, and 409 state conflict. Do not use 200 for every outcome.

## Lab walkthrough 3 — Plain Spring versus Boot

Create a small ApplicationContext with Java configuration, then compare it with a Boot application using auto-configuration.

**Reference solution**

List which capabilities were explicitly registered in the plain context and which Boot supplies conditionally. Inspect the condition evaluation report; do not describe Boot as a different dependency-injection container.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
