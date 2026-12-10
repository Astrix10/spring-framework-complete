# Spring Framework Core and IoC Container — Interview Preparation

## Five-part answer framework

1. **Definition:** what problem the capability solves.
2. **Mechanism:** actual runtime, lifecycle, request, data, or message flow.
3. **Example:** code-level or production scenario.
4. **Failure mode:** one realistic edge case and how to debug it.
5. **Trade-off:** when you would choose a simpler alternative.

## Core questions

1. **What is the difference between BeanFactoryPostProcessor and BeanPostProcessor?**
2. **When is a singleton created?**
3. **Why is constructor injection preferred?**
4. **What happens when two beans implement the same interface?**
5. **Why does a prototype injected into a singleton not refresh on every call?**
6. **How does Spring implement many annotation-driven features?**

Read the [model answers and explanations](questions/answers-and-explanations.md) after attempting to answer aloud without notes.

## Scenario drill

Inject a prototype collaborator into a singleton, demonstrate that it is reused, then use ObjectProvider for fresh lookup. Publish an OrderPlaced event and test the listener.

Answer in this order: requirements and assumptions, architecture/sequence, data and failure boundary, tests, telemetry, and trade-offs.

## Self-assessment

- [ ] I can explain the core mechanism without listing annotations.
- [ ] I can draw the flow and explain each component's responsibility.
- [ ] I can implement the basic pattern from a blank file.
- [ ] I can debug at least two failure modes.
- [ ] I can justify the trade-off against an alternative.
