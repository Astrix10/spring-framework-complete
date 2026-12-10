# Performance, Security, and Production Design — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Profile a slow endpoint

Load-test a slow endpoint, capture a JFR recording, inspect thread/CPU/allocations, and identify the dominant cost.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: establish a baseline and percentile distribution, state a bottleneck hypothesis, change one variable, rerun same load, and attach raw evidence. Do not infer from one local timing.

## Lab walkthrough 2 — Connection pool capacity

Estimate connection need from throughput, average transaction time, and database capacity; test pool saturation.

**Reference solution**

Reference solution: instrument active/idle/pending connections and acquisition latency; cap pool based on DB limits; reduce transaction duration before increasing concurrency.

## Lab walkthrough 3 — Cache stampede and security review

Add cache refresh behavior and run a threat review on the API.

**Reference solution**

Reference solution: test concurrent cold misses, expiry, stale data and invalidation; threat-model untrusted URL, object ID authorization, body-size, and secrets handling.

## Chapter example

```java
// A bounded executor prevents unbounded queue growth.
@Bean
ThreadPoolTaskExecutor reportExecutor() {
    var executor = new ThreadPoolTaskExecutor();
    executor.setCorePoolSize(4);
    executor.setMaxPoolSize(8);
    executor.setQueueCapacity(200);
    executor.setThreadNamePrefix("report-");
    executor.setRejectedExecutionHandler(
        new ThreadPoolExecutor.CallerRunsPolicy());
    executor.initialize();
    return executor;
}

// For SQL, inspect the plan before adding an index:
// EXPLAIN (ANALYZE, BUFFERS) SELECT ...
```

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
