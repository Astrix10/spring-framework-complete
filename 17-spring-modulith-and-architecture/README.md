# Chapter 17 — Spring Modulith and Modular Monolith Architecture

**Stage:** Architecture  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Build well-structured Spring Boot applications with explicit module boundaries, domain events, verification, documentation, and integration testing.

## Learning objectives
- [ ] Design modules around business capabilities and domain boundaries.
- [ ] Verify module dependencies and detect cycles.
- [ ] Publish and consume application events with reliable semantics.
- [ ] Compare modular monoliths and microservices using operational constraints.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
- Modular monoliths, bounded contexts and domain-driven design basics
- Spring Modulith module detection and allowed dependencies
- ApplicationModule, module interfaces and named interfaces
- Module dependency verification and cycle detection
- Application events, event publication registry and transactional event patterns
- Module integration tests and documentation generation
- Boundary enforcement, shared kernel and anti-corruption layers
- When to extract a module into a microservice

## Practical labs
1. Split the Order Service into order, inventory, payment, and notification modules.
2. Add module verification tests to CI.
3. Publish an OrderPlaced event and test module-level integration.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
