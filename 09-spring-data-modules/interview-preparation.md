# Spring Data Modules Beyond JPA — Interview Preparation

## Five-part answer framework

1. **Definition:** what problem the capability solves.
2. **Mechanism:** actual runtime, lifecycle, request, data, or message flow.
3. **Example:** code-level or production scenario.
4. **Failure mode:** one realistic edge case and how to debug it.
5. **Trade-off:** when you would choose a simpler alternative.

## Core questions

1. **Does Spring Data make all stores interchangeable?**
2. **How would you design Redis cache keys?**
3. **Why is Elasticsearch not usually the source of truth?**
4. **When is R2DBC appropriate?**
5. **What is query-first modelling in Cassandra?**

Read the [model answers and explanations](questions/answers-and-explanations.md) after attempting to answer aloud without notes.

## Scenario drill

Build a search document from domain events and query it with filters/pagination.

Answer in this order: requirements and assumptions, architecture/sequence, data and failure boundary, tests, telemetry, and trade-offs.

## Self-assessment

- [ ] I can explain the core mechanism without listing annotations.
- [ ] I can draw the flow and explain each component's responsibility.
- [ ] I can implement the basic pattern from a blank file.
- [ ] I can debug at least two failure modes.
- [ ] I can justify the trade-off against an alternative.
