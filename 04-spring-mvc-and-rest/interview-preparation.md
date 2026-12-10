# Spring MVC and REST APIs — Interview Preparation

## Five-part answer framework

1. **Definition:** what problem the capability solves.
2. **Mechanism:** actual runtime, lifecycle, request, data, or message flow.
3. **Example:** code-level or production scenario.
4. **Failure mode:** one realistic edge case and how to debug it.
5. **Trade-off:** when you would choose a simpler alternative.

## Core questions

1. **What happens after DispatcherServlet receives a request?**
2. **What is the difference between @Controller and @RestController?**
3. **How does @RequestBody become a Java object?**
4. **When should an API return 201 versus 202?**
5. **How do you test a controller without booting the full application?**

Read the [model answers and explanations](questions/answers-and-explanations.md) after attempting to answer aloud without notes.

## Scenario drill

Add bounded page size, sort allowlist, and optional status filter.

Answer in this order: requirements and assumptions, architecture/sequence, data and failure boundary, tests, telemetry, and trade-offs.

## Self-assessment

- [ ] I can explain the core mechanism without listing annotations.
- [ ] I can draw the flow and explain each component's responsibility.
- [ ] I can implement the basic pattern from a blank file.
- [ ] I can debug at least two failure modes.
- [ ] I can justify the trade-off against an alternative.
