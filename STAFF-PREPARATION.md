# SDE3 / Staff Engineer Preparation

This track is embedded in the Spring curriculum. It focuses on technical depth, system ownership, engineering judgment, and the ability to lead decisions across service and team boundaries.

## What the levels require

| Dimension | SDE2 expectation | SDE3 expectation | Staff expectation |
|---|---|---|---|
| Implementation | Delivers a well-tested feature | Owns a service or complex subsystem | Shapes reusable technical direction across teams |
| Framework depth | Uses Spring APIs correctly | Explains runtime behavior and failure modes | Defines platform patterns and migration strategy |
| Design | Designs a component | Designs service boundaries and distributed workflows | Aligns architecture with business, reliability, security, and cost |
| Operations | Uses dashboards and runbooks | Leads incident diagnosis and prevention | Establishes SLOs, operational standards, and systemic improvements |
| Performance | Fixes obvious bottlenecks | Profiles and capacity-plans a service | Balances fleet-wide cost, performance, and platform constraints |
| Communication | Explains implementation | Defends trade-offs and mentors peers | Writes RFCs, builds consensus, and influences cross-team decisions |

## Chapter-level practice

For every chapter, complete these five drills:

1. **Explain:** teach the concept, lifecycle, and call path without notes.
2. **Debug:** diagnose a realistic failure using logs, metrics, traces, thread dumps, heap dumps, SQL plans, or framework diagnostics as appropriate.
3. **Design:** compare at least two viable approaches and write an ADR.
4. **Measure:** define a workload and baseline; measure latency percentiles, throughput, resource use, and error rate where relevant.
5. **Operate:** define alerts, runbook actions, safe rollout, rollback, and recovery.

## Cross-cutting SDE3 topics

- Spring bean lifecycle, post-processors, proxy boundaries, circular dependencies, startup time and AOT constraints.
- Transaction propagation, isolation anomalies, optimistic/pessimistic locking, connection-pool sizing and database saturation.
- API compatibility, idempotency, pagination, rate limiting, validation and error contracts.
- Authentication/authorization boundaries, OAuth2/OIDC, secrets, auditability and threat modeling.
- Retry budgets, timeouts, bulkheads, circuit breakers, backpressure and graceful degradation.
- Outbox/inbox, duplicate delivery, ordering, schema evolution, sagas and reconciliation.
- Modular monolith versus microservices, ownership boundaries, data ownership and evolutionary architecture.
- Observability, SLOs, error budgets, incident command, postmortems and capacity planning.
- JVM profiling, GC, thread pools, virtual threads, reactive execution and resource lifecycle.
- Deployment safety, backward-compatible migrations, canary/blue-green rollout and rollback.

## Staff-level behaviors

A Staff engineer is expected to improve the system beyond the immediate ticket:
- Identify recurring classes of failure and remove their systemic causes.
- Establish standards that reduce cognitive load without hiding important trade-offs.
- Make ownership, operational responsibilities, and escalation paths explicit.
- Coordinate migrations across producers, consumers, databases, and teams.
- Communicate risks and options in concise RFCs and design reviews.
- Mentor engineers through reasoning and review rather than prescribing unexplained solutions.
- Measure whether a platform or architecture investment produced the intended outcome.

## Capstone — Enterprise Order Lifecycle

Build a production-minded order lifecycle with Spring Boot, PostgreSQL, a message broker, Spring Security, observability, and automated tests.

Required behavior:
- Create orders with idempotent request handling.
- Reserve inventory with concurrency control and expiry.
- Integrate payment through a timeout-safe adapter and provider idempotency key.
- Persist business state and outbox events atomically.
- Publish events with retry and deduplication; document delivery guarantees.
- Handle duplicate, delayed, out-of-order, and poison messages.
- Reconcile stuck or ambiguous workflows without double-charging.
- Enforce authorization and maintain an audit trail.
- Expose metrics, traces, logs, SLOs, dashboards, and runbooks.
- Deploy with health checks, graceful shutdown, backward-compatible migrations, and rollback.

### Required design questions

1. What is the source of truth for each business fact?
2. Which operations are atomic, and which are eventually consistent?
3. What happens if a payment succeeds but the response is lost?
4. How do concurrent requests avoid overselling inventory?
5. How are idempotency keys scoped, retained, and protected from collision?
6. How do you avoid retry amplification and cascading failure?
7. How are event schemas evolved without lockstep deployments?
8. How do operators replay or reconcile failed workflows safely?
9. What are the SLOs and the user-visible consequences of missing them?
10. What changes at 10x traffic, multi-region operation, or strict data-residency constraints?

### Deliverables

- C4 context/container/component diagrams and sequence diagrams.
- ADRs for persistence, messaging, consistency, security, and deployment.
- API/event contracts and compatibility policy.
- Runnable source, automated tests, and reproducible local environment.
- Load-test report with workload, environment, baseline, repeated measurements, and limitations.
- Threat model, production-readiness review, runbook, and incident simulation.
- Migration and rollback plan.
- Ten-minute design defense and retrospective.

## Design review scoring

Score each dimension from 0–4: 0 = absent, 1 = weak, 2 = acceptable, 3 = strong, 4 = exceptional and evidence-backed.

| Dimension | Review question |
|---|---|
| Problem framing | Are requirements, constraints, and assumptions explicit? |
| Correctness | Are invariants, consistency, concurrency, and failure semantics sound? |
| Simplicity | Is complexity justified by measurable needs? |
| Resilience | Are timeouts, retries, overload, recovery, and degradation addressed? |
| Security | Are trust boundaries, least privilege, secrets, and auditability covered? |
| Operability | Can the team detect, diagnose, mitigate, and recover? |
| Evolution | Can APIs, schemas, data, and deployments evolve safely? |
| Economics | Are infrastructure cost and engineering complexity considered? |
| Influence | Are ownership, migration coordination, and stakeholder impact clear? |

A strong design is not the one with the most technologies. It is the simplest design that satisfies the requirements and has a credible path for operating and evolving it.
