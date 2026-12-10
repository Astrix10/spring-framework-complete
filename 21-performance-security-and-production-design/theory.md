# Performance, Security, and Production Design — Theory

## Purpose

Tune real Spring workloads using measurement, query plans, cache strategy, pool sizing, safe concurrency, secure defaults, and production readiness reviews.

## Core concepts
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

## Execution model

Performance is an end-to-end property. Increasing worker threads can increase contention and database saturation. Pool sizes should be budgeted against database capacity and replica count. Caches change consistency and invalidation semantics. Tune from representative load tests and production measurements, not isolated microbenchmarks.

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

Performance is an end-to-end property. Increasing worker threads can increase contention and database saturation. Pool sizes should be budgeted against database capacity and replica count. Caches change consistency and invalidation semantics. Tune from representative load tests and production measurements, not isolated microbenchmarks.
