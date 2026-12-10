# Spring Framework Modules vs the Wider Spring Ecosystem

The phrase “Spring Framework” is often used casually to mean the whole Spring ecosystem. Technically, the project boundaries matter.

## Spring Framework modules

- Core Container: `spring-core`, `spring-beans`, `spring-context`, `spring-expression`.
- AOP: `spring-aop`, `spring-aspects` and optional weaving/instrumentation support.
- Data Access/Integration: `spring-jdbc`, `spring-tx`, `spring-orm`, `spring-oxm`, messaging and JMS support.
- Web: `spring-web`, `spring-webmvc`, `spring-webflux`, `spring-websocket`.
- Testing: `spring-test`.

## Broader Spring portfolio projects covered here

- Spring Boot: opinionated application bootstrap, auto-configuration, starters and production features.
- Spring Data: repository abstractions and store-specific modules such as JPA, JDBC, MongoDB, Redis, Elasticsearch, Cassandra, Neo4j and R2DBC.
- Spring Security: authentication, authorization, OAuth2, OIDC, sessions and related projects.
- Spring Cloud: distributed configuration, discovery, routing, load balancing, circuit breakers, messaging, contracts and cloud integrations.
- Spring AI: model APIs, ChatClient, embeddings, vector stores, RAG, advisors, tool calling, MCP, sessions and evaluation.
- Other projects: Integration, Batch, Kafka, AMQP, GraphQL, gRPC, Modulith, HATEOAS, REST Docs, LDAP, Vault, Session, Shell and Web Services.

## Learning relationship

```text
Spring Framework (container, AOP, web, data access, testing)
              |
              +---- Spring Boot (application platform and auto-configuration)
                         |
                         +---- Spring Data / Security / AI / Batch / Integration
                         +---- Spring Cloud for distributed application patterns
                         +---- Spring Modulith for modular application boundaries
```

This is a conceptual map, not a strict dependency graph. Individual projects can be used independently or together, subject to their published compatibility requirements.
