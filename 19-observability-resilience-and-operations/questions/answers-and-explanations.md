# Observability, Resilience, and Operations — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. Logs versus metrics versus traces?

**Model answer**

Logs record discrete events; metrics aggregate numeric measurements over time; traces connect spans across a single request/workflow. Each answers a different operational question.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. What is metric cardinality?

**Model answer**

The number of unique time series created by label combinations. Using user IDs or order IDs as labels can create unbounded cardinality and overwhelm metrics infrastructure.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. What is an SLO?

**Model answer**

A service-level objective is a target for a user-relevant service indicator over a defined window, such as 99.9% successful requests under a latency threshold.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. Why should timeout precede retry?

**Model answer**

Without a timeout, one attempt can wait indefinitely and consume resources. A bounded timeout provides a per-attempt limit; retry policy must then fit within the overall deadline.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. How should readiness differ from liveness?

**Model answer**

Readiness controls whether the instance should receive traffic; liveness controls whether the process should be restarted. They should not share identical dependency checks by default.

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
