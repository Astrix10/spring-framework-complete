# Spring Framework to Enterprise — Complete Learning Repository

A structured learning curriculum for Spring Framework and the wider Spring ecosystem, designed to take a learner from core concepts to enterprise implementation and SDE-2/SDE-3 interview readiness.

> **Learning standard:** each chapter now has a complete study package: explanatory theory, internal execution notes, Mermaid diagrams, worked code, lab walkthroughs/reference solutions, and interview model answers. Runnable Maven applications are separately identified; a documented exercise is never described as CI-verified code.

## Start here

1. Read [the learning roadmap](ROADMAP.md) and [curriculum index](docs/curriculum-index.md).
2. Start with [Chapter 00 — Prerequisites and Ecosystem](00-prerequisites-and-ecosystem/STUDY-GUIDE.md).
3. Follow chapters 01–22 in sequence. Each chapter's **STUDY-GUIDE.md** is the entry point and links its theory, diagrams, internals, labs, solutions, and interview answers.
4. Track actual completion evidence in [PROGRESS.md](PROGRESS.md); do not mark a chapter complete just because it was read.

## Curriculum

| Stage | Chapter | Main outcome |
|---|---|---|
| Orientation | [00 — Prerequisites and Ecosystem](00-prerequisites-and-ecosystem/STUDY-GUIDE.md) | Java/JVM, HTTP, SQL, Maven, testing, and Spring project boundaries |
| Core framework | [01 — Spring Core](01-spring-framework-core/STUDY-GUIDE.md) | IoC, DI, bean definitions, lifecycle, scopes, events |
| Core framework | [02 — AOP and Proxying](02-spring-aop-and-proxying/STUDY-GUIDE.md) | Advice, pointcuts, proxy boundaries, transactions |
| Application platform | [03 — Spring Boot](03-spring-boot/STUDY-GUIDE.md) | Startup, auto-configuration, config, Actuator |
| Web | [04 — Spring MVC and REST](04-spring-mvc-and-rest/STUDY-GUIDE.md) | DispatcherServlet, REST contracts, validation, errors |
| Web | [05 — WebFlux and Reactive](05-spring-webflux-and-reactive/STUDY-GUIDE.md) | Reactive Streams, Reactor, backpressure, WebClient |
| Web foundations | [06 — Validation and API Errors](06-validation-and-api-errors/STUDY-GUIDE.md) | Jakarta Validation, binding, ProblemDetail |
| Data access | [07 — JDBC and Transactions](07-spring-jdbc-and-transactions/STUDY-GUIDE.md) | JdbcClient, transaction manager, propagation, isolation |
| Data access | [08 — Data JPA and Hibernate](08-spring-data-jpa-and-hibernate/STUDY-GUIDE.md) | Persistence context, fetch plans, locking, migrations |
| Data access | [09 — Spring Data Modules](09-spring-data-modules/STUDY-GUIDE.md) | MongoDB, Redis, search, Cassandra, graph, R2DBC |
| Security | [10 — Spring Security](10-spring-security/STUDY-GUIDE.md) | Filter chain, authentication, authorization, OAuth2/OIDC |
| Quality | [11 — Testing](11-spring-testing/STUDY-GUIDE.md) | Unit, slice, integration, Testcontainers, contracts |
| Distributed systems | [12 — Spring Cloud](12-spring-cloud/STUDY-GUIDE.md) | Discovery, Gateway, resilience, contracts |
| Messaging | [13 — Messaging](13-messaging-kafka-amqp-pulsar/STUDY-GUIDE.md) | Kafka, AMQP, Pulsar, outbox, idempotency |
| Integration | [14 — Spring Integration](14-spring-integration/STUDY-GUIDE.md) | Channels, endpoints, routing, EIP |
| Enterprise | [15 — Spring Batch](15-spring-batch/STUDY-GUIDE.md) | Chunking, restart, retry/skip, partitioning |
| APIs | [16 — GraphQL/gRPC/WebSocket](16-graphql-grpc-websocket-and-docs/STUDY-GUIDE.md) | API paradigm selection and contracts |
| Architecture | [17 — Spring Modulith](17-spring-modulith-and-architecture/STUDY-GUIDE.md) | Module boundaries, events, modular monoliths |
| AI engineering | [18 — Spring AI](18-spring-ai/STUDY-GUIDE.md) | ChatClient, RAG, tools, memory, evaluation, safety |
| Production | [19 — Observability and Resilience](19-observability-resilience-and-operations/STUDY-GUIDE.md) | Metrics, traces, SLOs, resilience |
| Production | [20 — Deployment and Cloud Native](20-deployment-cloud-native-and-native-image/STUDY-GUIDE.md) | Containers, Kubernetes, AOT/native, rollout |
| Production | [21 — Performance and Production Design](21-performance-security-and-production-design/STUDY-GUIDE.md) | Profiling, pools, caching, threat modeling |
| Interview | [22 — Interview and System Design](22-interview-preparation-and-system-design/STUDY-GUIDE.md) | Spoken answers, debugging, architecture decisions |

## Standard chapter package

Every chapter folder contains:

- `theory.md` — explanatory lessons and code examples.
- `diagrams/README.md` — GitHub-rendered Mermaid flow diagrams.
- `internal-working.md` — execution trace and debugging guide.
- `examples/README.md` — lab walkthroughs and expected evidence.
- `exercises/solutions.md` — reference solutions and verification checklists.
- `questions/answers-and-explanations.md` — model answers and interview reasoning.
- `interview-preparation.md` — verbal practice and scenario drills.

## Runnable labs versus documented walkthroughs

The [runnable lab index](labs/README.md) lists the Maven projects that can currently be built and tested in CI. Chapter-level reference solutions explain implementation and verification, but they are not standalone executable projects unless explicitly listed there. This distinction is intentional and must remain accurate.

## Technology baseline

See [VERSION-MATRIX.md](VERSION-MATRIX.md) for the checked-on date, Java baseline, Spring Boot/Framework release line, and Spring Cloud/Data/Security/AI compatibility. Use the matching BOMs and official release documentation before upgrading.

## Quality policy

A chapter is complete only when the learner can explain the mechanism, run the lab, demonstrate tests, solve exercises, answer the interview bank, and document evidence. See [the authoring and completion standard](docs/chapter-authoring-checklist.md).

## Run the existing starter lab

```bash
cd labs/order-service
mvn --batch-mode verify
mvn spring-boot:run
```

The Order Service uses an in-memory H2 database for local learning and is not a production persistence/security baseline. See [labs/README.md](labs/README.md) for scope and commands.

**Status:** all 23 chapters have a teaching package and reference walkthroughs. Only the Maven applications listed in the runnable-lab index are currently CI-verified. More chapter labs should be promoted into standalone projects with code and tests, chapter by chapter.
