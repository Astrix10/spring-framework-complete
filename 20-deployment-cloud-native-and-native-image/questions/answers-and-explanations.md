# Deployment, Cloud-Native Spring, and Native Images — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. What is the difference between readiness and liveness probes?

**Model answer**

Readiness controls traffic eligibility; liveness determines whether the container should be restarted. Startup probes can protect slow-starting applications from premature liveness failures.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. Why run as non-root?

**Model answer**

It limits damage if the application is compromised and reduces the privileges available inside the container. Use a dedicated user and minimal filesystem permissions.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. What is an expand/contract migration?

**Model answer**

First add backward-compatible schema elements, then deploy code that can use them, migrate data, and only later remove old schema. It allows old and new application versions to coexist during rolling deployment.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. When choose native image?

**Model answer**

When startup time or memory footprint is a business constraint and the workload tolerates longer build/compatibility work. Measure end-to-end throughput and operational behavior, not startup alone.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. What should a graceful shutdown do?

**Model answer**

Stop accepting new work, mark the instance unready, allow in-flight requests/messages to finish within a bounded timeout, and close resources cleanly.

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
