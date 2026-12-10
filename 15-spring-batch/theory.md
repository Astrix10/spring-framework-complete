# Spring Batch — Complete Theory Guide

> **Learning intent:** Design repeatable, restartable, observable batch jobs with explicit transaction checkpoints, fault tolerance, and scaling limits.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

A batch job is operationally different from a request handler. It processes a potentially large data set over time and must survive partial failure. Job metadata, execution parameters, checkpoints, and idempotent writes determine whether restart is safe.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Job identity and parameters:** JobInstance is identified by the job and identifying parameters. Re-running with the same identity may be a restart rather than a new business run.
- **Chunk-oriented processing:** Reader supplies items, processor transforms/filters them, writer persists a chunk, and transaction commit occurs at the configured interval.
- **Skip and retry:** Skip handles known bad records within a limit; retry handles transient failures. They are different policies and need separate classification.
- **Restartability:** Persist reader state and use stable input identity. Writers should be idempotent or keyed so a restart does not duplicate externally visible effects.
- **Partitioning and concurrency:** Partitioning divides a workload into independent ranges. Ensure partitions do not overlap, metadata is consistent, and downstream systems can handle concurrent writes.

## 3. Runtime / execution model

JobLauncher starts a Job with identifying parameters. JobRepository records JobInstance, JobExecution, StepExecution, and ExecutionContext metadata. A chunk step reads items, optionally processes them, writes a chunk inside a transaction, then commits a checkpoint. On restart, the reader and step restore state from the last committed execution context.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
@Bean
Step importStep(
        JobRepository jobRepository,
        PlatformTransactionManager transactionManager,
        ItemReader<ImportRow> reader,
        ItemProcessor<ImportRow, Account> processor,
        ItemWriter<Account> writer) {
    return new StepBuilder("importStep", jobRepository)
        .<ImportRow, Account>chunk(100, transactionManager)
        .reader(reader)
        .processor(processor)
        .writer(writer)
        .faultTolerant()
        .skip(InvalidRecordException.class)
        .skipLimit(50)
        .retry(TransientDataAccessException.class)
        .retryLimit(3)
        .build();
}
```

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Choose chunk processing for large streaming datasets with transactional writes; use a tasklet for bounded one-step operations. Keep chunk size aligned to memory, transaction duration, and database/broker limits. Do not use a unique timestamp parameter merely to bypass restart semantics unless every run truly represents new input.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- A restart duplicates data because writer side effects were not idempotent. Use natural keys/upserts or a business-run ledger.
- An oversized chunk holds locks and memory too long. Measure transaction duration and tune chunk size with realistic data.
- Skip policy silently discards too much data. Set skip limits, write rejects to an auditable file/table, and alert on skip rate.
- Two partitions overlap. Define stable non-overlapping ranges and test boundary coverage/no duplicates.

## 7. Testing strategy

Test at the boundary where the claim is made. Use a unit test for deterministic business rules; a Spring slice for framework binding/configuration; a full application test for wiring; and real infrastructure (typically Testcontainers or an equivalent controlled environment) when database, broker, or protocol semantics are part of the requirement. Include negative cases and failure paths, not only the happy path.

## 8. Production checklist

- [ ] Configuration is typed, validated, and externalized; secrets are not committed.
- [ ] Timeouts, retries, resource limits, and failure semantics are explicit where relevant.
- [ ] Logs/metrics/traces expose useful behavior without leaking payloads or credentials.
- [ ] Tests cover success, invalid input, missing resources, concurrency/failure, and boundary conditions.
- [ ] Dependency versions follow the repository's [version matrix](../VERSION-MATRIX.md) and official release-train compatibility.
- [ ] The design explains its consistency, idempotency, and recovery guarantees.

## 9. Self-check

Without looking at the code, explain the mental model, draw the execution path, identify two failure modes, and justify one alternative design. Then answer the questions in [answers and explanations](questions/answers-and-explanations.md).
