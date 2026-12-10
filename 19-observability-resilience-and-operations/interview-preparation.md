# Observability, Resilience, and Operations — Interview Preparation

## Five-part answer framework

1. **Definition:** what problem the capability solves.
2. **Mechanism:** actual runtime, lifecycle, request, data, or message flow.
3. **Example:** code-level or production scenario.
4. **Failure mode:** one realistic edge case and how to debug it.
5. **Trade-off:** when you would choose a simpler alternative.

## Core questions

1. **Logs versus metrics versus traces?**
2. **What is metric cardinality?**
3. **What is an SLO?**
4. **Why should timeout precede retry?**
5. **How should readiness differ from liveness?**

Read the [model answers and explanations](questions/answers-and-explanations.md) after attempting to answer aloud without notes.

## Scenario drill

Simulate slow and failing downstream behavior and compare timeout/retry/circuit breaker.

Answer in this order: requirements and assumptions, architecture/sequence, data and failure boundary, tests, telemetry, and trade-offs.

## Self-assessment

- [ ] I can explain the core mechanism without listing annotations.
- [ ] I can draw the flow and explain each component's responsibility.
- [ ] I can implement the basic pattern from a blank file.
- [ ] I can debug at least two failure modes.
- [ ] I can justify the trade-off against an alternative.
