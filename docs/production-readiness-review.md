# Production Readiness Review

Use this checklist before exposing a Spring service to production. Mark each item Pass, Fail, N/A, or Risk Accepted and link evidence. An unchecked item is not a pass.

## Architecture and correctness
- [ ] Service ownership, dependencies, and data ownership are documented.
- [ ] API and event contracts have compatibility and deprecation policies.
- [ ] Transaction boundaries, consistency model, and idempotency are explicit.
- [ ] Concurrency and duplicate-request behavior are tested.
- [ ] Schema migration is backward-compatible and has a recovery plan.

## Reliability
- [ ] Timeouts are configured at every network boundary.
- [ ] Retries are bounded and do not amplify overload.
- [ ] Circuit breakers and bulkheads are used only where justified.
- [ ] Graceful degradation and dependency-failure behavior are tested.
- [ ] Shutdown, draining, readiness, liveness, and startup behavior are verified.
- [ ] Backup, restore, replay, and reconciliation procedures are exercised.

## Security
- [ ] Authentication and authorization are tested on positive and negative paths.
- [ ] Secrets are externalized and rotation is documented.
- [ ] Sensitive data is protected in transit, at rest, logs, and traces.
- [ ] Dependency and container vulnerabilities are reviewed.
- [ ] Threat model, audit requirements, and data retention are documented.

## Observability and operations
- [ ] SLIs and SLOs reflect user-visible outcomes.
- [ ] Logs, metrics, and traces correlate across service boundaries.
- [ ] Alerts are actionable and tied to runbooks.
- [ ] Dashboards cover traffic, errors, latency, saturation, and business signals.
- [ ] On-call ownership, escalation, and incident communication are defined.
- [ ] A failure/game-day exercise has been completed.

## Performance and cost
- [ ] Load profile, concurrency, payload sizes, and test environment are documented.
- [ ] p50/p95/p99 latency, throughput, error rate, CPU, memory, and pool saturation are measured.
- [ ] Database query plans and connection-pool sizing are reviewed.
- [ ] Capacity headroom and scaling limits are understood.
- [ ] Cost drivers and scaling economics are estimated.

## Delivery and change safety
- [ ] CI gates include relevant unit, integration, contract, and security tests.
- [ ] Deployment is repeatable and artifacts are traceable.
- [ ] Canary/rolling/blue-green strategy is documented as appropriate.
- [ ] Rollback and forward-fix criteria are explicit.
- [ ] Feature flags and configuration changes have owners and review dates.

## Decision
- **Review date:**
- **Reviewers:**
- **Decision:** Ready / Ready with accepted risks / Not ready
- **Accepted risks and owners:**
- **Evidence links:**
