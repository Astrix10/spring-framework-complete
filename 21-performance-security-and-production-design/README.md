# Chapter 21 — Performance, Security, and Production Design

**Stage:** Production engineering  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Tune real Spring workloads using measurement, query plans, cache strategy, pool sizing, safe concurrency, secure defaults, and production readiness reviews.

## Learning objectives
- [ ] Profile before tuning and define measurable performance goals.
- [ ] Tune JPA, connection pools, executors, caches, and messaging consumers.
- [ ] Review security, dependency, and configuration risks.
- [ ] Design graceful degradation and production readiness into services.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
- JVM profiling, JFR, heap dumps, thread dumps and allocation analysis
- Hibernate SQL logs, query plans, N+1, pagination and batch writes
- HikariCP sizing, transaction duration and database connection budgets
- Tomcat/Jetty thread pools, virtual threads, task executors and queue limits
- Caching: cache-aside, write-through, invalidation, TTL, stampede prevention
- Reactive versus imperative throughput and blocking boundaries
- API resource limits, validation, serialization, compression and pagination
- Security review: authentication, authorization, CSRF/CORS, secrets, SSRF and injection
- Dependency scanning, SBOM, patching and secure configuration
- Production readiness review: SLO, dashboards, alerts, backup, recovery and runbooks

## Practical labs
1. Load-test an API and identify the bottleneck using traces and profiles.
2. Tune connection-pool size using a concurrency model.
3. Add cache stampede protection and test stale-data behaviour.
4. Run a security checklist against an API service.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
