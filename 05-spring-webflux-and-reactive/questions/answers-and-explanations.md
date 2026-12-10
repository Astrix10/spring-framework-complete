# Spring WebFlux and Reactive Programming — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. What is the difference between Mono and Flux?

**Model answer**

Mono models zero or one value; Flux models zero to many values. Both are publishers and are lazy until subscription.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. What is backpressure?

**Model answer**

Backpressure is a demand protocol that lets a subscriber communicate how many elements it can consume. It prevents a fast producer from overwhelming a slower downstream, provided operators and integrations preserve bounded demand.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. Does using WebClient make an application non-blocking?

**Model answer**

No. WebClient is non-blocking, but the complete request path must avoid blocking operations. A blocking repository or `block()` call can still stall event-loop threads.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. How should retry be configured?

**Model answer**

Retry only transient failures, bound attempts, use backoff and jitter, respect a total request deadline, and ensure the operation is safe to repeat. Do not retry validation, authorization, or other deterministic client errors.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. When would you choose MVC instead of WebFlux?

**Model answer**

MVC is often simpler for conventional CRUD services using blocking JDBC and synchronous libraries. WebFlux is useful for high-concurrency I/O and streaming when the full stack can remain non-blocking.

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
