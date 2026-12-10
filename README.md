# Spring Framework to Enterprise — Complete Learning Repository

A structured, hands-on curriculum covering the **Spring Framework and the wider Spring ecosystem**: Spring Core, AOP, Spring Boot, Spring MVC, WebFlux, Spring Data JPA, other Spring Data modules, Spring Security, Spring Cloud, Spring AI, messaging, integration, batch, testing, observability, and production engineering.

**Learning sequence:** understand the concept → inspect internal behaviour → run a working lab → solve questions → complete an exercise → build an integrated project → explain the trade-offs in an interview.

> This repository deliberately separates the **Spring Framework modules** from the wider **Spring portfolio projects**. Spring Boot, Spring Data, Spring Security, Spring Cloud, and Spring AI are part of the broader Spring ecosystem; they are not all modules inside the `spring-framework` artifact. The curriculum covers the ecosystem together while preserving those boundaries.

## Start here

1. Review [prerequisites and the ecosystem map](00-prerequisites-and-ecosystem/README.md).
2. Follow the [roadmap](ROADMAP.md) in order.
3. Study [Spring Framework Core and the IoC Container](01-spring-framework-core/README.md) before moving to Boot.
4. Run the working [Order Service lab](labs/order-service/README.md).
5. Use [PROGRESS.md](PROGRESS.md) to track mastery.

## Curriculum

| Stage | Chapter | Coverage |
|---|---|---|
| Orientation | [00 — Prerequisites and Ecosystem](00-prerequisites-and-ecosystem/README.md) | Java, HTTP, SQL, Maven, testing, Spring portfolio map |
| Core framework | [01 — Spring Core](01-spring-framework-core/README.md) | IoC, DI, beans, lifecycle, scopes, events, SpEL, validation |
| Core framework | [02 — Spring AOP](02-spring-aop-and-proxying/README.md) | Proxies, advice, pointcuts, interceptors, transaction proxying |
| Application platform | [03 — Spring Boot](03-spring-boot/README.md) | Auto-configuration, starters, config, profiles, Actuator, packaging |
| Web | [04 — Spring MVC and REST](04-spring-mvc-and-rest/README.md) | DispatcherServlet, controllers, REST, binding, exception handling |
| Web | [05 — Spring WebFlux](05-spring-webflux-and-reactive/README.md) | Reactor, Mono/Flux, backpressure, WebClient, reactive data |
| Web foundations | [06 — Validation and API Errors](06-validation-and-api-errors/README.md) | Jakarta Validation, binding, ProblemDetail, error contracts |
| Data access | [07 — Spring JDBC and Transactions](07-spring-jdbc-and-transactions/README.md) | JdbcClient, JdbcTemplate, transaction manager, propagation, isolation |
| Data access | [08 — Spring Data JPA and Hibernate](08-spring-data-jpa-and-hibernate/README.md) | Entities, repositories, JPQL, relationships, N+1, locking, auditing |
| Data access | [09 — Spring Data Modules](09-spring-data-modules/README.md) | MongoDB, Redis, Elasticsearch, Cassandra, Neo4j, JDBC, R2DBC |
| Security | [10 — Spring Security](10-spring-security/README.md) | Filter chain, authn/authz, JWT, OAuth2, OIDC, CSRF, method security |
| Quality | [11 — Spring Testing](11-spring-testing/README.md) | TestContext, test slices, MockMvc, WebTestClient, Testcontainers, contracts |
| Distributed systems | [12 — Spring Cloud](12-spring-cloud/README.md) | Config, discovery, Gateway, LoadBalancer, Circuit Breaker, Stream, Contract, Kubernetes |
| Messaging | [13 — Messaging](13-messaging-kafka-amqp-pulsar/README.md) | Spring Kafka, RabbitMQ/AMQP, Pulsar, retries, DLT, outbox, idempotency |
| Integration | [14 — Spring Integration](14-spring-integration/README.md) | Channels, endpoints, routers, filters, transformers, adapters, EIP |
| Enterprise | [15 — Spring Batch](15-spring-batch/README.md) | Jobs, steps, chunking, restartability, skip/retry, partitioning |
| APIs | [16 — GraphQL, gRPC, WebSocket](16-graphql-grpc-websocket-and-docs/README.md) | GraphQL, gRPC, STOMP, WebSocket, REST Docs, HATEOAS, SOAP |
| Architecture | [17 — Spring Modulith](17-spring-modulith-and-architecture/README.md) | Modular monoliths, module boundaries, events, verification |
| AI engineering | [18 — Spring AI](18-spring-ai/README.md) | ChatClient, models, embeddings, vector stores, RAG, advisors, tools, MCP, evaluation |
| Production | [19 — Observability and Resilience](19-observability-resilience-and-operations/README.md) | Actuator, Micrometer, tracing, SLOs, retries, circuit breakers |
| Production | [20 — Deployment and Cloud Native](20-deployment-cloud-native-and-native-image/README.md) | Docker, Kubernetes, AOT, native images, CI/CD, rollouts |
| Production | [21 — Performance and Security](21-performance-security-and-production-design/README.md) | Profiling, pools, caching, threat modelling, production readiness |
| Interview | [22 — Interview and System Design](22-interview-preparation-and-system-design/README.md) | Conceptual, debugging, coding, architecture and scenario rounds |

## Technology baseline

The repository records a **checked-on date and a compatibility policy** in [VERSION-MATRIX.md](VERSION-MATRIX.md). The starter labs use Java 21 and Spring Boot 4.2.0 as the learning baseline. Spring Boot 4.2.0 requires Java 17 or later and Spring Framework 7.1.0 or later. Spring Cloud 2026.0.0 documents support for Boot 4.2.0. Spring AI 2.1.x requires Boot 4.2.x. Always use the matching BOMs and re-check release-train compatibility before upgrades.

## Repository layout

```text
spring-framework-complete/
├── 00-prerequisites-and-ecosystem/
├── 01-spring-framework-core/ ... 22-interview-preparation-and-system-design/
├── labs/
│   ├── order-service/                 # MVC + validation + Data JPA starter lab
│   └── spring-ai-quickstart/          # ChatClient starter lab
├── projects/                          # Multi-stage enterprise projects
├── docs/                              # Module map, version policy, glossary
├── resources/                         # Official documentation links
├── .github/workflows/                 # CI for runnable Maven labs
├── ROADMAP.md
├── PROGRESS.md
└── VERSION-MATRIX.md
```

## Quality and verification

- [Runnable lab index](labs/README.md) distinguishes executable starter applications from chapter lab briefs.
- [Chapter authoring checklist](docs/chapter-authoring-checklist.md) defines what a completed chapter must contain.
- [Security policy](SECURITY.md) documents safe use of educational examples.
- [Latest quality review](docs/quality-review-2026-12-11.md) records findings and remaining gaps.

## Standard chapter workflow

The initial curriculum provides chapter guides, theory primers, internal-working notes, lab briefs, progressive exercise prompts, question-bank starters, and interview-preparation checklists. The question files seed each topic bank; they are not yet exhaustive question-and-answer sets. Two Maven starter applications are included as runnable code. The other chapter labs are guided implementation work and should be expanded and verified as each topic is studied. A chapter is complete only after its examples and tests are implemented and verified, its exercises are completed, and scenario questions can be answered without notes.

## Working rules

- Use constructor injection for required collaborators.
- Prefer explicit, type-safe configuration over scattered string literals.
- Keep controllers thin; put business rules in application/domain services.
- Use DTOs at API boundaries; do not expose persistence entities by default.
- Use transactions around clear business operations, not arbitrary long workflows.
- Never commit real credentials, API keys, tokens, or production data.
- Use dependency BOMs. Do not manually mix Spring Framework, Boot, Cloud, Data, Security, or AI versions without a documented compatibility reason.
- Use Javadoc for public Java classes and methods in labs.
- Treat all AI output and retrieved content as untrusted; authorize tools independently of prompts.

## Run the starter lab

```bash
cd labs/order-service
mvn spring-boot:run
```

Then call `GET http://localhost:8080/api/orders`. The lab uses an in-memory H2 database for local practice. It is a teaching example, not a production persistence configuration.

For Spring AI, see [the ChatClient quickstart](labs/spring-ai-quickstart/README.md). Configure credentials through environment variables; do not put keys in source control.

## Official documentation

- [Spring Framework Reference](https://docs.spring.io/spring-framework/reference/)
- [Spring Boot Reference](https://docs.spring.io/spring-boot/reference/)
- [Spring Data](https://docs.spring.io/spring-data/reference/)
- [Spring Security](https://docs.spring.io/spring-security/reference/)
- [Spring Cloud](https://docs.spring.io/spring-cloud-release/reference/)
- [Spring AI](https://docs.spring.io/spring-ai/reference/)
- [Spring Projects directory](https://spring.io/projects)

**Status:** The ecosystem curriculum, chapter study scaffolds, six project briefs, and two Maven starter applications are initialized. Chapter-specific runnable labs and full question/answer banks remain iterative learning work; see [PROGRESS.md](PROGRESS.md).
