# Chapter 22 — Spring Interview Preparation and System Design

**Stage:** Interview readiness  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Turn conceptual knowledge into clear explanations, code walkthroughs, debugging ability, and architecture decisions for SDE-2/SDE-3 interviews.

## Learning objectives
- [ ] Explain Spring fundamentals in concise interview-ready language.
- [ ] Trace a request through the Spring stack and diagnose common production issues.
- [ ] Design APIs, persistence, security, messaging, and distributed workflows.
- [ ] Defend trade-offs with failure modes, operational cost, and measurable constraints.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
- Spring Core, bean lifecycle, scopes, DI and proxy mechanics
- Boot auto-configuration, configuration precedence and starters
- MVC request lifecycle, validation and exception design
- Transactions, JPA persistence context, N+1 and concurrency control
- Security filter chain, OAuth2 and JWT validation
- Cloud discovery, gateway, circuit breaker, messaging and contracts
- AI integration, RAG, evaluation, prompt safety and tool authorization
- System design: order management, payment, inventory, notification and audit services
- Distributed transactions, saga, outbox, idempotency and eventual consistency
- Debugging: startup failures, bean cycles, 401/403, lazy loading, pool exhaustion, lag and timeouts

## Practical labs
1. Deliver a 10-minute Order Service architecture walkthrough.
2. Debug seeded failures in dependency injection, transactions, JPA, security, and messaging.
3. Design a resilient order workflow with outbox, saga, retries, and observability.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
