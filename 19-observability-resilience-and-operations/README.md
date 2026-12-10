# Chapter 19 — Observability, Resilience, and Operations

**Stage:** Production engineering  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Instrument Spring services with health, metrics, logs, traces, SLOs, and resilient failure-handling patterns.

## Learning objectives
- [ ] Expose safe health and readiness signals.
- [ ] Correlate logs, metrics, and traces across services.
- [ ] Use timeouts, retries, circuit breakers, rate limits, and bulkheads with failure budgets.
- [ ] Diagnose production incidents using evidence instead of guesswork.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
- Spring Boot Actuator endpoint exposure and health groups
- Micrometer metrics, Observation API, tags, cardinality and histograms
- Distributed tracing, trace/span IDs, OpenTelemetry and context propagation
- Structured logs, correlation IDs, log sampling and privacy controls
- Health/readiness/liveness probes and graceful shutdown
- Timeout budgets, retries, jitter, circuit breakers, bulkheads and rate limits
- Resilience4j integration and fallback semantics
- SLOs, SLIs, error budgets, alert design and incident runbooks
- Database pool, thread pool, queue depth and consumer-lag metrics

## Practical labs
1. Instrument Order Service with Actuator and custom business metrics.
2. Add trace propagation across two services.
3. Simulate a downstream outage and compare timeout/retry/circuit-breaker strategies.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
