# Spring Cloud and Distributed Systems — Theory

## Purpose

Build resilient microservices with centralized configuration, discovery, routing, client-side load balancing, circuit breakers, messaging, contracts, and cloud integrations.

## Core concepts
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

## Execution model

Spring Cloud projects are separately released and aligned through a release train. The BOM maps a supported Spring Boot generation to compatible Cloud artifacts. A gateway or discovery server does not eliminate distributed-systems failure: network partitions, stale configuration, partial failure, duplicate messages, and inconsistent data still require explicit design.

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

Spring Cloud projects are separately released and aligned through a release train. The BOM maps a supported Spring Boot generation to compatible Cloud artifacts. A gateway or discovery server does not eliminate distributed-systems failure: network partitions, stale configuration, partial failure, duplicate messages, and inconsistent data still require explicit design.
