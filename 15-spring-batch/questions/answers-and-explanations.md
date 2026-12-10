# Spring Batch — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. What is a JobInstance?

**Model answer**

It represents a logical job run identified by the job name and identifying JobParameters. A JobExecution is one attempt to execute that instance; restarts create additional executions for the same instance.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. What does chunk size control?

**Model answer**

It controls how many items are read/processed/written within a transaction checkpoint. Larger chunks can improve throughput but increase memory, transaction duration, lock time, and reprocessing after failure.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. Skip versus retry?

**Model answer**

Skip classifies records that should be rejected and continued past, within a limit. Retry handles transient failures that may succeed on another attempt. Do not retry permanent validation errors or skip infrastructure outages.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. How does restartability work?

**Model answer**

The JobRepository persists execution metadata and the ExecutionContext saves restart state at commit boundaries. Readers/writers must use stable input identity and idempotent effects to avoid duplication.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. When is partitioning appropriate?

**Model answer**

When a workload can be split into independent non-overlapping partitions with manageable shared-resource contention. Partition boundaries and downstream capacity must be explicit.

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
