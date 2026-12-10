# Spring Cloud — Distributed Boundaries and Failure Handling

## 1. Compatibility first
Spring Cloud is released in coordinated trains. Import the Cloud BOM paired with the selected Boot generation. Dependency resolution alone does not prove a random train combination is supported.

## 2. Discovery and routing
Discovery locates instances; load balancing selects an instance; a gateway applies edge policy and routing. None guarantees that the selected instance or downstream dependency is healthy for this request. Kubernetes may provide native service discovery; do not add a second registry without a need.

## 3. Timeouts and retry budgets
Every remote call needs a timeout. Retries must be bounded and depend on operation idempotency. Multiple layers each retrying can amplify a single request into many downstream attempts.

Use end-to-end deadlines and retry budgets. Apply backoff with jitter where appropriate. Circuit breakers limit calls to a failing dependency; they do not replace timeouts or capacity planning.

## 4. Partial failure and consistency
A remote call can time out after the remote side committed. The caller cannot know whether the operation happened. Use idempotency keys and durable operation state.

A local DB transaction does not atomically include another service or broker by default. Use outbox, inbox deduplication, saga state, and compensating actions. Document eventual consistency.

## 5. Configuration and secrets
Centralized configuration helps consistency, but refresh is not automatically safe for every property or in-flight operation. Define rollout and rollback behaviour. Store secrets in a secret manager with least-privilege access and rotation.

## 6. Stream and contracts
Use Cloud Stream when its binder abstraction solves a real portability/integration need. Understand consumer groups, partitions, retries, and broker-specific guarantees. Contract tests verify interface expectations; they do not replace operational failure tests.

## Official references
- [Spring Cloud Release Train](https://docs.spring.io/spring-cloud-release/reference/)
- [Spring Cloud Circuit Breaker](https://docs.spring.io/spring-cloud-circuitbreaker/reference/)
- [Spring Cloud Stream](https://docs.spring.io/spring-cloud-stream/reference/)
