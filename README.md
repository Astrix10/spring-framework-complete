# Spring Framework to Enterprise

A structured, project-based learning repository for the **Spring Framework and the wider Spring ecosystem**, organized with the same chapter-first learning discipline as [Java Core to Enterprise](https://github.com/Astrix10/java-core-to-enterprise).

**Learning sequence:** Understand the theory → inspect internal workings → study diagrams → run complete examples → solve questions → complete exercises → build projects → defend architecture decisions.

The target is practical engineering depth for **SDE2, SDE3, and Staff Engineer** interviews and real production ownership. It is not an annotation cheat sheet.

## Start here

1. Read [ROADMAP.md](ROADMAP.md) and [VERSION-MATRIX.md](VERSION-MATRIX.md).
2. Review the [chapter authoring standard](CHAPTER-STANDARD.md) and [SDE3 / Staff preparation path](STAFF-PREPARATION.md).
3. Begin with [Chapter 00 — Prerequisites and Spring Ecosystem](00-prerequisites-and-ecosystem/STUDY-GUIDE.md).
4. Study chapters in sequence; each chapter's `STUDY-GUIDE.md` is currently the navigation entry point.
5. Track demonstrated evidence in [PROGRESS.md](PROGRESS.md).

## Curriculum

| Directory | Topics |
|---|---|
| [00-prerequisites-and-ecosystem](00-prerequisites-and-ecosystem/) | Java/JVM, HTTP, SQL, Maven, testing, dependency management, Spring ecosystem |
| [01-spring-framework-core](01-spring-framework-core/) | IoC, DI, bean definitions, lifecycle, scopes, events, resources, SpEL |
| [02-spring-aop-and-proxying](02-spring-aop-and-proxying/) | AOP, JDK/CGLIB proxies, advice, interception, self-invocation |
| [03-spring-boot](03-spring-boot/) | Startup, auto-configuration, conditions, configuration, Actuator, AOT |
| [04-spring-mvc-and-rest](04-spring-mvc-and-rest/) | DispatcherServlet, REST, HTTP contracts, binding, serialization |
| [05-spring-webflux-and-reactive](05-spring-webflux-and-reactive/) | Reactor, backpressure, event loops, WebClient, reactive trade-offs |
| [06-validation-and-api-errors](06-validation-and-api-errors/) | Jakarta Validation, error contracts, ProblemDetail |
| [07-spring-jdbc-and-transactions](07-spring-jdbc-and-transactions/) | JDBC, transaction managers, propagation, isolation, connection pools |
| [08-spring-data-jpa-and-hibernate](08-spring-data-jpa-and-hibernate/) | Persistence context, Hibernate, query plans, locking, migrations |
| [09-spring-data-modules](09-spring-data-modules/) | Redis, MongoDB, search, Cassandra, Neo4j, R2DBC |
| [10-spring-security](10-spring-security/) | Filter chain, authentication, authorization, OAuth2/OIDC |
| [11-spring-testing](11-spring-testing/) | Unit, slice, integration, Testcontainers, contract testing |
| [12-spring-cloud](12-spring-cloud/) | Gateway, discovery, configuration, resilience, contracts |
| [13-messaging-kafka-amqp-pulsar](13-messaging-kafka-amqp-pulsar/) | Kafka, AMQP, delivery semantics, outbox/inbox, idempotency |
| [14-spring-integration](14-spring-integration/) | Channels, adapters, routers, Enterprise Integration Patterns |
| [15-spring-batch](15-spring-batch/) | Jobs, chunking, restartability, retry/skip, partitioning |
| [16-graphql-grpc-websocket-and-docs](16-graphql-grpc-websocket-and-docs/) | GraphQL, gRPC, WebSocket, RSocket, API documentation |
| [17-spring-modulith-and-architecture](17-spring-modulith-and-architecture/) | Modular monoliths, module boundaries, application events |
| [18-spring-ai](18-spring-ai/) | ChatClient, RAG, tools, MCP, evaluation, safety |
| [19-observability-resilience-and-operations](19-observability-resilience-and-operations/) | Metrics, traces, logs, SLOs, incident response |
| [20-deployment-cloud-native-and-native-image](20-deployment-cloud-native-and-native-image/) | Containers, Kubernetes, AOT/native, rollout |
| [21-performance-security-and-production-design](21-performance-security-and-production-design/) | Profiling, capacity, caching, security, production readiness |
| [22-interview-preparation-and-system-design](22-interview-preparation-and-system-design/) | Coding, debugging, system design, architecture defense |

## Standard chapter package

The target chapter structure mirrors Java Core to Enterprise:

```text
chapter-name/
├── README.md
├── theory.md
├── internal-working.md
├── diagrams/
├── examples/
├── questions/
│   ├── beginner.md
│   ├── intermediate.md
│   ├── advanced.md
│   ├── output-based.md
│   ├── scenario-based.md
│   ├── answers-and-explanations.md
│   └── interview-ready-answers.md
├── exercises/
│   ├── questions.md
│   └── solutions/
└── interview-preparation.md
```

Existing `STUDY-GUIDE.md` files remain valid entry points during migration. See [CHAPTER-STANDARD.md](CHAPTER-STANDARD.md) for detailed content and quality requirements.

## Projects

- [Runnable labs](labs/README.md) — Maven projects and verified commands.
- [Order Service](labs/order-service/README.md) — MVC, persistence, and API practice.
- [Spring Core Lifecycle](labs/spring-core-lifecycle/) — container and bean lifecycle.
- [Spring AI Quickstart](labs/spring-ai-quickstart/README.md) — Spring AI integration.

A documented walkthrough is not automatically a runnable or CI-verified project. The lab index is the source of truth for execution claims.

## SDE3 / Staff preparation

Each chapter should go beyond API usage into internals, failure diagnosis, performance measurement, architecture decisions, security, operations, and evolutionary design. The [Staff Preparation Path](STAFF-PREPARATION.md) defines the capstone, design-review rubric, and evidence expectations.

## Version and official references

Use [VERSION-MATRIX.md](VERSION-MATRIX.md) for the repository's declared compatibility baseline. Spring modules have independent release trains; align Spring Boot, Spring Framework, Spring Cloud, Spring Data, Spring Security, and Spring AI through their supported compatibility guidance.

- [Spring Framework Reference](https://docs.spring.io/spring-framework/reference/)
- [Spring Boot Reference](https://docs.spring.io/spring-boot/reference/)
- [Spring Security Reference](https://docs.spring.io/spring-security/reference/)
- [Spring Data Reference](https://docs.spring.io/spring-data/)
- [Spring Cloud Reference](https://docs.spring.io/spring-cloud/reference/)

## Learning workflow

1. Study theory and diagrams.
2. Trace runtime behavior and inspect framework internals.
3. Run, test, and modify complete examples.
4. Attempt questions before reading answers.
5. Complete exercises and chapter projects.
6. Debug a failure and document the evidence.
7. Write an ADR and complete the design review.
8. Update [PROGRESS.md](PROGRESS.md).

**Completion means demonstrated understanding and reproducible evidence—not merely reading a chapter.**
