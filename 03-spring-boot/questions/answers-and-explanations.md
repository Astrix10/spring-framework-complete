# Spring Boot — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. How does auto-configuration decide whether to create a bean?

**Model answer**

Auto-configuration classes are imported and guarded by conditions. Conditions can inspect classpath, existing beans, properties, resources, and web application type. A missing-bean condition allows user configuration to take precedence.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. How do you debug a missing auto-configured bean?

**Model answer**

Read the condition evaluation report, check whether required classes are on the classpath, inspect relevant properties, and look for an application-defined bean that caused a back-off condition.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. What is the difference between @Value and @ConfigurationProperties?

**Model answer**

`@Value` injects individual values and can use expressions. `@ConfigurationProperties` binds a cohesive configuration namespace to a typed object and supports structured validation and metadata.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. Why should Actuator endpoints be restricted?

**Model answer**

Some endpoints reveal environment values, bean information, configuration, mappings, or operational details. Expose the minimum set, protect sensitive endpoints with authorization/network controls, and avoid secrets in configuration output.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. What is the difference between liveness and readiness?

**Model answer**

Liveness answers whether the process should be restarted; readiness answers whether it should receive traffic. A dependency outage should not automatically cause every instance to fail liveness and restart-loop.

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
