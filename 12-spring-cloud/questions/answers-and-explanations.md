# Spring Cloud and Distributed Systems — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. Why are retries dangerous?

**Model answer**

They multiply traffic during failure and can repeat side effects. Retry only transient errors, bound attempts, use jitter/deadlines, and require idempotency for writes.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. What does a circuit breaker do?

**Model answer**

It tracks outcomes and temporarily blocks calls after a configured failure threshold, allowing a dependency to recover. It is not a replacement for a timeout or bulkhead.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. What is the difference between discovery and load balancing?

**Model answer**

Discovery identifies available service instances; load balancing selects one for a particular request. They are related but distinct responsibilities.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. When should a fallback be used?

**Model answer**

When the system has a meaningful degraded behavior, such as cached/stale read data or a clear unavailable response. It should not silently return fabricated success for a critical write.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. How do you avoid retry storms?

**Model answer**

Use timeouts, retry budgets, exponential backoff with jitter, concurrency limits/bulkheads, and a deadline propagated across service hops.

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
