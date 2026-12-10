# Spring Batch — Internal Working and Debugging

## Execution trace

JobLauncher starts a Job with identifying parameters. JobRepository records JobInstance, JobExecution, StepExecution, and ExecutionContext metadata. A chunk step reads items, optionally processes them, writes a chunk inside a transaction, then commits a checkpoint. On restart, the reader and step restore state from the last committed execution context.

## What to inspect

1. **Configuration:** resolved properties, selected profile, dependency versions, and auto-configuration/registration conditions.
2. **Object or request boundary:** which Spring component receives the call first, and which adapter/resolver/interceptor runs next.
3. **Resource ownership:** who opens/closes the connection, subscription, context, thread, or stream?
4. **Failure mapping:** where are exceptions translated, retried, rolled back, acknowledged, or returned?
5. **Evidence:** logs, metrics, traces, query counts, thread dumps, broker offsets, or test output.

## Debugging playbook

1. Reproduce the issue with the smallest test or request.
2. State the expected lifecycle/contract as a sequence of steps.
3. Add a breakpoint or telemetry at the boundary—not everywhere.
4. Compare expected and actual execution order.
5. Check the relevant Spring proxy/context/resource boundary.
6. Fix the underlying design/configuration and add a regression test.

## Chapter-specific failure catalogue

1. A restart duplicates data because writer side effects were not idempotent. Use natural keys/upserts or a business-run ledger.
2. An oversized chunk holds locks and memory too long. Measure transaction duration and tune chunk size with realistic data.
3. Skip policy silently discards too much data. Set skip limits, write rejects to an auditable file/table, and alert on skip rate.
4. Two partitions overlap. Define stable non-overlapping ranges and test boundary coverage/no duplicates.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
