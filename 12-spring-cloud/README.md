# Chapter 12 — Spring Cloud and Distributed Systems

**Stage:** Distributed systems  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Build resilient microservices with centralized configuration, discovery, routing, client-side load balancing, circuit breakers, messaging, contracts, and cloud integrations.

## Learning objectives
- [ ] Explain the problems Spring Cloud addresses and what it does not solve.
- [ ] Build service discovery, centralized configuration, gateway routing, and client-side load balancing.
- [ ] Apply timeouts, retries, circuit breakers, rate limits, and bulkheads without retry storms.
- [ ] Use Cloud Stream, Bus, Contract, Kubernetes, Vault, and deployment integrations appropriately.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Deep dive

Read the [deep dive](deep-dive.md) for Release-train compatibility, retry budgets, partial failure, and distributed consistency.

## Topic map
- Release trains, Spring Cloud BOM and Boot compatibility mapping
- Spring Cloud Config Server/Client, repositories, refresh and encryption considerations
- Service discovery: Eureka, Consul, Zookeeper and Kubernetes-native discovery
- Spring Cloud LoadBalancer and service instance selection
- Spring Cloud Gateway: route predicates, filters, rate limiting, retries, security
- Circuit Breaker integration with Resilience4j, fallback and bulkhead concepts
- Declarative HTTP clients: OpenFeign and HTTP Service Clients decision points
- Spring Cloud Stream binders, functional programming model, consumer groups and partitions
- Spring Cloud Bus for distributed configuration refresh and events
- Spring Cloud Contract for producer/consumer verification
- Spring Cloud Kubernetes config, discovery and health integration
- Spring Cloud Vault, Consul, Task, Function, Zookeeper and Netflix projects
- Distributed tracing, correlation IDs, config drift and operational failure modes

## Practical labs
1. Build two services registered with a discovery server.
2. Add a gateway with route predicates and a rate limiter.
3. Introduce a circuit breaker with timeout and fallback tests.
4. Publish an event through Spring Cloud Stream and verify consumer-group behaviour.
5. Write a Spring Cloud Contract for a service boundary.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
