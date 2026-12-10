# Testing Spring Applications — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. When would you use @WebMvcTest instead of @SpringBootTest?

**Model answer**

Use WebMvcTest when the behavior is request mapping, binding, validation, serialization, or MVC advice. Use SpringBootTest when cross-layer wiring or full auto-configuration is part of what you need to prove.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. Why use Testcontainers?

**Model answer**

It provisions the real database or broker in a reproducible disposable environment, exposing dialect, protocol, and configuration behavior that mocks or in-memory substitutes can hide.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. What does Spring TestContext cache?

**Model answer**

It caches ApplicationContext instances for tests with equivalent context configuration. Excessive unique test configurations increase startup cost and can lead to memory pressure.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. How do you test asynchronous code reliably?

**Model answer**

Prefer controllable schedulers/clocks or bounded eventual assertions over arbitrary Thread.sleep. Verify completion, timeout, cancellation, and error paths explicitly.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. What is a consumer-driven contract test?

**Model answer**

A consumer publishes the interactions it relies on; the provider verifies that its implementation satisfies them. This detects service contract drift without requiring every consumer in an end-to-end environment.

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
