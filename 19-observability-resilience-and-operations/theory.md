# Observability, Resilience, and Operations — Theory

## Purpose

Instrument Spring services with health, metrics, logs, traces, SLOs, and resilient failure-handling patterns.

## Core concepts
- Spring Boot Actuator endpoint exposure and health groups
- Micrometer metrics, Observation API, tags, cardinality and histograms
- Distributed tracing, trace/span IDs, OpenTelemetry and context propagation
- Structured logs, correlation IDs, log sampling and privacy controls
- Health/readiness/liveness probes and graceful shutdown
- Timeout budgets, retries, jitter, circuit breakers, bulkheads and rate limits
- Resilience4j integration and fallback semantics
- SLOs, SLIs, error budgets, alert design and incident runbooks
- Database pool, thread pool, queue depth and consumer-lag metrics

## Execution model

Metrics describe aggregated measurements, logs record discrete events, and traces connect work across boundaries. High-cardinality labels can overwhelm metrics backends. Retry policies amplify load during outages unless bounded by an end-to-end timeout budget and retry budget.

## Design and implementation guidance

- Keep framework boundaries explicit and separate transport, application, domain, persistence, and integration responsibilities.
- Make failure behaviour visible: timeouts, retries, transaction boundaries, validation, and error contracts must be intentional.
- Keep configuration external and typed. Never store secrets in source control.
- Add tests at the boundary where behaviour matters, using real infrastructure where the infrastructure itself is under test.

## Common mistakes

- Treating an annotation as magic without understanding the container, proxy, lifecycle, or execution boundary behind it.
- Mixing dependency versions instead of using the compatible BOM or release train.
- Putting all business logic in controllers or repository interfaces.
- Assuming an in-memory test proves production database, broker, or cloud behaviour.
- Logging credentials, personal data, tokens, or untrusted prompts.

## Key takeaway

Metrics describe aggregated measurements, logs record discrete events, and traces connect work across boundaries. High-cardinality labels can overwhelm metrics backends. Retry policies amplify load during outages unless bounded by an end-to-end timeout budget and retry budget.
