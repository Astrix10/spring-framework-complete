# Spring Framework to Enterprise — Roadmap

Follow the learning order below. It deliberately starts with the Spring Framework container, then adds the application platform, web/data/security, distributed systems, and AI engineering.

## Stage 0 — Prerequisites and architecture
Java 21 language/JVM essentials, annotations/reflection, Maven, HTTP, SQL, transactions, testing, Git, Docker; Spring Framework versus Boot and ecosystem project boundaries.

## Stage 1 — Spring Framework fundamentals
1. Core Container and IoC: bean definitions, dependency injection, component scanning, Java configuration, scopes, lifecycle, profiles, events, resources, SpEL, validation.
2. AOP: proxies, pointcuts, advice, interceptors, proxy limitations, transaction/caching/security proxy mechanics.

## Stage 2 — Application development with Spring Boot
3. Boot: starters, auto-configuration, conditional beans, externalized configuration, profiles, Actuator, logging, packaging, AOT.
4. Spring MVC: servlet request lifecycle, DispatcherServlet, REST controllers, data binding, message conversion, error contracts, pagination, testing.
5. WebFlux: Reactor, Mono/Flux, backpressure, WebClient, reactive repositories, non-blocking trade-offs.
6. Validation and API errors: Jakarta Validation, binding, method validation, ProblemDetail and input safety.

## Stage 3 — Data and persistence
7. Spring JDBC and transactions: JdbcClient/JdbcTemplate, connection pools, transaction managers, propagation, isolation, rollback.
8. Spring Data JPA/Hibernate: entity lifecycle, persistence context, relationships, repositories, JPQL, projections, specifications, pagination, locking, auditing, N+1, migrations.
9. Spring Data modules: JDBC, MongoDB, Redis, Elasticsearch, Cassandra, Neo4j, Couchbase, LDAP, R2DBC and REST.

## Stage 4 — Security and quality
10. Spring Security: filter chain, authentication, authorization, password encoding, sessions, CSRF/CORS, method security, OAuth2, OIDC and resource servers.
11. Testing: JUnit, Mockito, test slices, MockMvc, WebTestClient, Testcontainers, contract tests and CI.

## Stage 5 — Enterprise and distributed systems
12. Spring Cloud: Config, discovery, load balancing, Gateway, circuit breakers, HTTP clients, Stream, Bus, Contract, Kubernetes, Vault, Consul and related projects.
13. Messaging: Kafka, RabbitMQ/AMQP, Pulsar, retry/DLT, idempotency, outbox/inbox and event-driven design.
14. Spring Integration: channels, routers, gateways, adapters and Enterprise Integration Patterns.
15. Spring Batch: job/step model, chunking, tasklets, restartability, skip/retry, partitioning and operations.
16. API technologies: GraphQL, gRPC, WebSocket/STOMP, RSocket, REST Docs, HATEOAS and SOAP.
17. Spring Modulith: modular monolith boundaries, events, verification and module testing.

## Stage 6 — AI engineering and production
18. Spring AI: ChatClient, models, prompts, embeddings, vector stores, ingestion, RAG, advisors, session memory, tool calling, MCP, structured output, agents, multimodal workflows, evaluation, safety and observability.
19. Observability and resilience: Actuator, Micrometer, tracing, logs, metrics, SLOs, retry budgets and circuit breakers.
20. Deployment: Docker, buildpacks, Kubernetes, secrets, health probes, AOT, native images, CI/CD, canary and blue/green rollout.
21. Performance/security: profiling, SQL plans, caches, pools, concurrency, threat modelling and production readiness.
22. Interview/system design: explain, debug, code, design and defend trade-offs.

## Projects — complete in increasing complexity
1. **Task API:** Spring Core + Boot + MVC + validation + testing.
2. **Order Management Service:** MVC + Security + Data JPA + PostgreSQL + migrations + idempotency.
3. **Event-Driven Commerce Platform:** Cloud Gateway, service discovery, Kafka, outbox, saga, observability.
4. **Batch Reconciliation Engine:** Spring Batch + JDBC/JPA + restartable jobs + metrics.
5. **Enterprise Knowledge Assistant:** Spring AI + RAG + PGVector + authorization + evaluation + MCP tools.
6. **Modular Enterprise Platform:** Spring Modulith first, with selected modules extracted to services only when justified.

## Mastery gate
Do not mark a chapter complete because you have read it. You should be able to explain the internals, run the example, modify it, pass the tests, complete exercises, and solve at least one scenario-based problem.
