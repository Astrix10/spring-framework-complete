# Spring Data JPA and Hibernate — Theory

## Purpose

Master entity mapping, repository abstractions, query derivation, JPQL, specifications, pagination, transactions, locking, auditing, and ORM performance.

## Core concepts
- JPA versus Hibernate versus Spring Data JPA responsibilities
- EntityManager, persistence context, managed/detached/transient/removed states
- Entity identity, generated keys, embeddables, converters, inheritance mapping
- One-to-one, one-to-many, many-to-one, many-to-many and owning side
- Cascade types, orphan removal, entity equality and hashCode pitfalls
- Dirty checking, flush modes, flush versus commit, batching
- Repository interfaces, derived queries, @Query JPQL and native queries
- Projections, DTO queries, Specifications, Query by Example
- Pagination, sorting, Slice versus Page, count query costs
- Fetch joins, entity graphs, batch fetching, N+1 and lazy initialization
- Optimistic/pessimistic locking, @Version and lost updates
- Auditing, Envers overview, soft delete and multi-tenancy concepts
- Second-level cache, query cache caution, indexes, EXPLAIN plans
- Schema migration with Flyway/Liquibase; avoid production ddl-auto update

## Execution model

Hibernate tracks managed entity state inside the persistence context. At flush time it detects changes and emits SQL; flush is not the same as transaction commit. Lazy relationships are usually proxies or collection wrappers whose access may trigger SQL. Fetch planning should be based on use cases, not a blanket switch to eager relationships.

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

Hibernate tracks managed entity state inside the persistence context. At flush time it detects changes and emits SQL; flush is not the same as transaction commit. Lazy relationships are usually proxies or collection wrappers whose access may trigger SQL. Fetch planning should be based on use cases, not a blanket switch to eager relationships.
