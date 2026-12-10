# Chapter 15 — Spring Batch

**Stage:** Enterprise workloads  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Process large volumes of data reliably with jobs, steps, chunk processing, tasklets, restartability, skip/retry policies, partitioning, and operational metadata.

## Learning objectives
- [ ] Explain Job, Step, JobInstance, JobExecution, StepExecution, and JobRepository.
- [ ] Design chunk-oriented and tasklet-based processing.
- [ ] Implement restartable jobs with skip, retry, listeners, and execution parameters.
- [ ] Scale batch workloads using partitioning and controlled concurrency.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
- Batch concepts and domain model: job, step, execution, parameters, repository
- JobLauncher, JobOperator, JobExplorer and job lifecycle
- Chunk-oriented processing: ItemReader, ItemProcessor, ItemWriter
- Tasklet model and when to choose it
- Commit interval, transaction boundaries and checkpointing
- Skip, retry, backoff, fault tolerance and idempotent steps
- Job/step listeners, execution context and restartability
- Flow, conditional transitions, split flows and deciders
- Partitioning, local chunking and remote execution considerations
- Scheduling, job parameters, operational dashboards and metadata stores
- Testing jobs and steps; migration notes for Spring Batch 6

## Practical labs
1. Build a CSV-to-PostgreSQL import job.
2. Add validation, skip rules, retry rules, and an error file.
3. Restart a failed job from its last committed checkpoint.
4. Partition a job by customer or date range.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
