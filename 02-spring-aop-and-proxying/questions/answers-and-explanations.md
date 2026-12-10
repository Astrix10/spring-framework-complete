# Spring AOP and Proxy-Based Infrastructure — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. JDK proxy versus class-based proxy?

**Model answer**

A JDK proxy implements interfaces and delegates calls; a class-based proxy subclasses the target class. JDK proxies expose interface types, while class proxies are constrained by final classes/methods and subclassing rules.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. Why does self-invocation bypass @Transactional?

**Model answer**

The call `this.inner()` is a direct call on the target object, not a call through the Spring proxy. The transaction interceptor is not entered. Move the transactional operation to another bean or use a deliberate programmatic transaction boundary.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. What is around advice responsible for?

**Model answer**

It surrounds the invocation and can decide whether to proceed, transform arguments/results, and handle exceptions. The advice must preserve the intended semantics and call `proceed()` correctly.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. Can pointcut order affect correctness?

**Model answer**

Yes. Interceptor nesting changes which behavior wraps another. For example, retry outside a transaction may create a new transaction per attempt, whereas retry inside one transaction may repeat in a rollback-only context.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. How would you prevent sensitive data from leaking through logging aspects?

**Model answer**

Use an explicit audit allowlist, record identifiers and operation names rather than full payloads, mask fields at the DTO boundary, and test the log output for token/password leakage.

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
