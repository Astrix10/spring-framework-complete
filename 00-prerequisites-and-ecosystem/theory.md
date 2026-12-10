# Prerequisites and the Spring Ecosystem — Complete Theory Guide

> **Learning intent:** Build the language, build, protocol, database, testing, and dependency-management foundation needed to reason about Spring applications.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

Spring is not a single magic dependency. A running service is the result of several layers: Java/JVM execution, build-time dependency resolution, framework container behavior, application code, external infrastructure, and deployment configuration. Debugging becomes much easier when you can identify which layer owns a behavior.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Java and the JVM:** Know object identity, interfaces, generics, exceptions, records, collections, concurrency, class loading, heap/stack, and garbage collection. Spring uses these language and runtime mechanisms; it does not replace them.
- **Maven coordinates and dependency graph:** A dependency is identified by groupId, artifactId, version, type, and classifier. Transitive dependencies form a graph; dependency management supplies versions but does not itself add an artifact to the classpath.
- **BOMs and starters:** A BOM aligns versions for a family of related artifacts. A starter is a curated dependency entry point. A starter may bring many transitive libraries; inspect the resolved tree rather than assuming the POM tells the whole story.
- **HTTP and REST:** Know methods, status codes, headers, content negotiation, caching, authentication boundaries, and idempotency. REST semantics influence retries, client behavior, and API compatibility.
- **SQL and transactions:** Understand keys, constraints, indexes, joins, isolation, commit/rollback, and connection pools. ORM abstractions still execute SQL against a database with these properties.
- **Testing and delivery:** Separate unit, slice, integration, contract, and end-to-end tests. A green unit test cannot prove broker configuration or production database behavior.

## 3. Runtime / execution model

Start at the build: Maven resolves direct and transitive dependencies, applies dependency management and plugin configuration, compiles source, runs tests, and packages an artifact. At runtime the JVM loads classes from that artifact and its dependencies. Spring then interprets configuration metadata and manages application objects. HTTP requests, SQL connections, and broker messages cross separate protocol and infrastructure boundaries; Spring abstractions do not remove those boundaries.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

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

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Use the Spring Boot dependency-management baseline for a Boot application and add explicit version overrides only with a documented compatibility reason. Use plain Spring Framework when you need container capabilities without Boot's application platform. Select the data, messaging, and cloud abstraction from the consistency and operational requirements—not from the number of available starters.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- A dependency works in an IDE but fails in CI because the local Maven cache or JDK differs. Pin the JDK/build tool and use the Maven Wrapper.
- A manually overridden transitive library creates binary incompatibility. Inspect dependency:tree and the framework release train before overriding.
- A test passes with H2 but production PostgreSQL behaves differently. Use the production database engine in integration tests for database-specific semantics.
- A retry repeats a non-idempotent POST. Define idempotency at the API/business boundary before adding retries.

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
