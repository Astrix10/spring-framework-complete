# Spring Framework to Enterprise — Learning Roadmap

Follow the curriculum in order. Each chapter link opens its **STUDY-GUIDE.md**, which is the entry point for theory, internal workings, diagrams, examples, lab walkthroughs, solutions, and interview answers.

## Stage 0 — Prerequisites and ecosystem
- [Chapter 00 — Prerequisites and the Spring Ecosystem](00-prerequisites-and-ecosystem/STUDY-GUIDE.md): Java/JVM, Maven, HTTP, SQL, testing, dependency management, and Spring project boundaries.

## Stage 1 — Spring Framework fundamentals
- [Chapter 01 — Spring Core and IoC](01-spring-framework-core/STUDY-GUIDE.md): bean definitions, dependency injection, component scanning, Java configuration, scopes, lifecycle, profiles, events, resources, and SpEL.
- [Chapter 02 — AOP and Proxying](02-spring-aop-and-proxying/STUDY-GUIDE.md): proxies, pointcuts, advice, interceptors, self-invocation, and transaction/caching/security proxy mechanics.

## Stage 2 — Application development
- [Chapter 03 — Spring Boot](03-spring-boot/STUDY-GUIDE.md): starters, auto-configuration, conditional beans, externalized configuration, profiles, Actuator, logging, packaging, and AOT.
- [Chapter 04 — Spring MVC and REST](04-spring-mvc-and-rest/STUDY-GUIDE.md): servlet request lifecycle, DispatcherServlet, controllers, binding, message conversion, API errors, pagination, and tests.
- [Chapter 05 — Spring WebFlux](05-spring-webflux-and-reactive/STUDY-GUIDE.md): Reactor, Mono/Flux, backpressure, WebClient, reactive repositories, and non-blocking trade-offs.
- [Chapter 06 — Validation and API Errors](06-validation-and-api-errors/STUDY-GUIDE.md): Jakarta Validation, binding, method validation, ProblemDetail, and input safety.

## Stage 3 — Data and persistence
- [Chapter 07 — Spring JDBC and Transactions](07-spring-jdbc-and-transactions/STUDY-GUIDE.md): JdbcClient/JdbcTemplate, connection pools, transaction managers, propagation, isolation, and rollback.
- [Chapter 08 — Spring Data JPA/Hibernate](08-spring-data-jpa-and-hibernate/STUDY-GUIDE.md): entity lifecycle, persistence context, relationships, query plans, projections, locking, N+1, and migrations.
- [Chapter 09 — Spring Data Modules](09-spring-data-modules/STUDY-GUIDE.md): JDBC, MongoDB, Redis, Elasticsearch, Cassandra, Neo4j, R2DBC, and store-specific semantics.

## Stage 4 — Security and quality
- [Chapter 10 — Spring Security](10-spring-security/STUDY-GUIDE.md): filter chain, authentication, authorization, password encoding, sessions, CSRF/CORS, method security, OAuth2, OIDC, and resource servers.
- [Chapter 11 — Testing](11-spring-testing/STUDY-GUIDE.md): JUnit, Mockito, test slices, MockMvc, WebTestClient, Testcontainers, contract tests, and CI.

## Stage 5 — Enterprise and distributed systems
- [Chapter 12 — Spring Cloud](12-spring-cloud/STUDY-GUIDE.md): Config, discovery, load balancing, Gateway, circuit breakers, Stream, Contract, and cloud integrations.
- [Chapter 13 — Messaging](13-messaging-kafka-amqp-pulsar/STUDY-GUIDE.md): Kafka, RabbitMQ/AMQP, Pulsar, retry/DLT, idempotency, outbox/inbox, and event-driven design.
- [Chapter 14 — Spring Integration](14-spring-integration/STUDY-GUIDE.md): channels, routers, gateways, adapters, and Enterprise Integration Patterns.
- [Chapter 15 — Spring Batch](15-spring-batch/STUDY-GUIDE.md): job/step model, chunking, tasklets, restartability, skip/retry, partitioning, and operations.
- [Chapter 16 — API Technologies](16-graphql-grpc-websocket-and-docs/STUDY-GUIDE.md): GraphQL, gRPC, WebSocket/STOMP, RSocket, REST Docs, HATEOAS, and SOAP.
- [Chapter 17 — Spring Modulith](17-spring-modulith-and-architecture/STUDY-GUIDE.md): modular monolith boundaries, application events, verification, and module testing.

## Stage 6 — AI engineering and production
- [Chapter 18 — Spring AI](18-spring-ai/STUDY-GUIDE.md): ChatClient, prompts, embeddings, vector stores, ingestion, RAG, advisors, tools, MCP, evaluation, safety, and observability.
- [Chapter 19 — Observability and Resilience](19-observability-resilience-and-operations/STUDY-GUIDE.md): Actuator, Micrometer, tracing, logs, metrics, SLOs, retry budgets, and circuit breakers.
- [Chapter 20 — Deployment and Cloud Native](20-deployment-cloud-native-and-native-image/STUDY-GUIDE.md): Docker, buildpacks, Kubernetes, secrets, probes, AOT/native images, CI/CD, canary, and blue/green rollout.
- [Chapter 21 — Performance and Production Design](21-performance-security-and-production-design/STUDY-GUIDE.md): profiling, SQL plans, caching, pools, concurrency, threat modeling, and production readiness.
- [Chapter 22 — Interview and System Design](22-interview-preparation-and-system-design/STUDY-GUIDE.md): explain, debug, code, design, and defend trade-offs.

## Projects — increasing complexity

1. **Task API:** Spring Core + Boot + MVC + validation + testing.
2. **Order Management Service:** MVC + Security + Data JPA + PostgreSQL + migrations + idempotency.
3. **Event-Driven Commerce Platform:** Cloud Gateway, discovery, Kafka, outbox, saga, observability.
4. **Batch Reconciliation Engine:** Spring Batch + JDBC/JPA + restartable jobs + metrics.
5. **Enterprise Knowledge Assistant:** Spring AI + RAG + PGVector + authorization + evaluation + MCP tools.
6. **Modular Enterprise Platform:** Spring Modulith first, with selected modules extracted to services only when justified.

## Mastery gate

Do not mark a chapter complete because you have read it. You should be able to explain the internals, redraw the diagram, run the example, modify it, pass the tests, complete exercises, and solve at least one scenario-based problem. Record the evidence in [PROGRESS.md](PROGRESS.md).

## Verification commands

See [the runnable lab index](labs/README.md) for projects that can be executed with Maven and are included in CI. A prose walkthrough is useful learning material but is not equivalent to a tested application.
