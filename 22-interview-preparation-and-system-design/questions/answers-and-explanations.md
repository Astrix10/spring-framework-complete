# Spring Interview Preparation and System Design — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. How do you explain Spring IoC in 60 seconds?

**Model answer**

The container creates and wires objects from bean-definition metadata. Constructor injection declares dependencies; the container resolves candidates and manages lifecycle. This reduces manual object assembly and makes dependencies replaceable/testable. A singleton is one instance per bean definition per context.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. How would you debug a slow Order API?

**Model answer**

Start with p95/p99 latency and trace a representative request. Separate application CPU, lock/wait, database query time, connection acquisition, and downstream calls. Inspect query count/plans and pool metrics, form one hypothesis, change one variable, and verify under the same load.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. How do you guarantee an order event is not lost after database commit?

**Model answer**

Write the order change and outbox record in the same database transaction. A relay publishes committed outbox rows; consumers deduplicate event IDs and make side effects idempotent. This gives reliable eventual publication without a distributed DB/broker transaction.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. Why choose a modular monolith before microservices?

**Model answer**

It preserves in-process transactions and simpler operations while allowing explicit capability boundaries. Extract only when independent deployment, scaling, data ownership, or team autonomy justifies network and eventual-consistency costs.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. How would you approach a system-design interview?

**Model answer**

Clarify scope and SLOs, estimate traffic/data, identify ownership and consistency, draw components and key sequences, cover failure/retry/idempotency/security, then discuss capacity, observability, rollout, and trade-offs.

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
