# Spring Modulith and Modular Monolith Architecture — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. What is a modular monolith?

**Model answer**

One deployable application divided into modules with explicit, tested boundaries. It keeps in-process calls while reducing accidental coupling.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. Why use Spring Modulith?

**Model answer**

It helps detect modules, verify allowed dependencies, test interactions, document structure, and manage application-event patterns within a Spring Boot application.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. When should a module become a microservice?

**Model answer**

When independent deployment/scaling, data ownership, security, or team autonomy outweighs network and operational costs. Package size alone is not a reason.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. What is a named interface?

**Model answer**

A deliberately exposed API surface for another module. It avoids consumers reaching into internal packages and allows the module to evolve its implementation.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. Are in-process events durable?

**Model answer**

Not by default. An application event can coordinate modules inside a process, but a crash can lose follow-up work unless publication is persisted or bridged through an outbox/event registry.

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
