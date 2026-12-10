# Event-Driven Commerce Platform

## Goal
Split order, inventory, payment, notification, and fulfilment capabilities into independently deployable services after modelling the modular monolith.

## Suggested stack
Spring Cloud Gateway, Config, discovery, LoadBalancer, Kafka, Circuit Breaker, Cloud Contract, Micrometer.

## Acceptance criteria
Acceptance: outbox publishing, idempotent consumers, saga compensation, bounded retries, DLT operations, tracing across services, dashboard, failure drill.

## Deliverables
- Requirements and non-functional requirements
- Context/container/component diagrams
- API/event contracts and data model
- Implementation with professional Javadoc
- Unit, integration, contract and failure-injection tests
- Security and threat review
- Metrics, logs, traces, SLOs and runbook
- Deployment and rollback guide
- Architecture decision records and interview walkthrough
