# Validation, Binding, and API Error Contracts — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. Why validate at both controller and domain layers?

**Model answer**

Controller validation checks the incoming shape. Domain validation protects business invariants regardless of whether the operation comes from HTTP, messaging, a job, or another service. They serve different boundaries.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. What does @Valid do for nested objects?

**Model answer**

It cascades validation into the nested object or collection elements when the nested property is annotated appropriately. Without cascade validation, constraints inside the child object may not run.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. When is a class-level validator useful?

**Model answer**

When a rule depends on more than one property, such as an end date being after a start date. It should remain deterministic and should not perform remote lookups.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. What belongs in a ProblemDetail response?

**Model answer**

A stable error type/title/status/detail/instance and application-specific safe codes or field violations. Do not expose stack traces, SQL, credentials, or arbitrary rejected values.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. Why are database constraints still needed?

**Model answer**

Application validation can race or be bypassed by other writers. Unique, foreign-key, and check constraints protect integrity at the authoritative persistence boundary.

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
