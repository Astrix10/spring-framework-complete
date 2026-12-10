# Prerequisites and the Spring Ecosystem — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. What is the difference between Spring Framework and Spring Boot?

**Model answer**

Spring Framework provides core container, AOP, data-access, transaction, and web capabilities. Spring Boot builds an opinionated application platform on top: dependency management, starters, auto-configuration, externalized configuration, Actuator, and executable packaging. Boot uses Framework; it does not replace it.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. What does a BOM do?

**Model answer**

A BOM contributes dependency-management rules, usually a tested set of compatible versions. Importing a BOM does not add all managed dependencies to the classpath; a dependency still must be declared.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. What is the difference between a starter and a BOM?

**Model answer**

A starter is a dependency bundle that brings a capability and its transitive dependencies. A BOM aligns versions across dependencies. Many Boot starters rely on the Boot BOM, but the two solve different problems.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. Why can an H2 test pass while PostgreSQL fails?

**Model answer**

H2 and PostgreSQL differ in SQL dialect, type handling, locking, constraints, indexes, isolation, and query planning. Keep fast unit tests, but exercise production database behavior with PostgreSQL-backed integration tests.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. How do you investigate a dependency conflict?

**Model answer**

Inspect the effective POM and dependency tree, identify the path that introduces the unwanted version, and check the platform BOM's compatibility guidance. Prefer removing the conflicting declaration or using the managed version over adding arbitrary exclusions.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.


## Scenario questions

1. **Production incident:** A feature based on this chapter starts failing after deployment. What evidence would you gather first, and which execution boundary would you inspect?
2. **Scale:** Traffic increases by an order of magnitude. Which resource becomes the likely bottleneck, and how would you verify it?
3. **Correctness:** A request/message may be repeated after a timeout or crash. How do you preserve correctness?
4. **Design review:** What simpler alternative could meet the same requirement, and what would justify choosing the more complex Spring capability?

## Interview scoring rubric

- **2 points — Definition:** correct concept and responsibility.
- **2 points — Mechanism:** accurately describes lifecycle/request/data flow.
- **2 points — Example:** uses a credible code or production example.
- **2 points — Failure mode:** identifies a realistic edge case and mitigation.
- **2 points — Trade-off:** compares alternatives and explains why the chosen approach fits.

Target: 8/10 or higher, with no critical correctness gap.
