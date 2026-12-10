# Performance, Security, and Production Design — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. How do you start performance tuning?

**Model answer**

Define the user-visible target and reproduce the workload. Capture latency percentiles, throughput, errors, CPU, heap, thread states, DB pool waits, and query plans before forming a bottleneck hypothesis.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. Why can increasing the DB connection pool reduce performance?

**Model answer**

It can increase concurrent work beyond database capacity, causing lock/contention, context switching, and memory pressure. Pool size should reflect database capacity and measured transaction duration.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. How do you prevent cache stampede?

**Model answer**

Coordinate refreshes, collapse concurrent requests, use stale-while-revalidate or bounded locks, and apply jitter to expiration. Preserve correctness and tenant isolation.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. What is SSRF?

**Model answer**

Server-side request forgery occurs when an attacker causes the service to make requests to unintended destinations, often internal services or metadata endpoints. Validate destinations and resolved IPs, restrict redirects and egress, and use allowlists where possible.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. What belongs in a production readiness review?

**Model answer**

SLOs/dashboards, alert/runbooks, dependency/secret controls, rate and size limits, backup/restore, capacity/pool sizing, graceful shutdown, rollback, data migration, and incident ownership.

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
