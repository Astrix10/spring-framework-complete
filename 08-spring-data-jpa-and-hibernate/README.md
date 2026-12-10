# Chapter 08 — Spring Data JPA and Hibernate

**Stage:** Data access  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Master entity mapping, repository abstractions, query derivation, JPQL, specifications, pagination, transactions, locking, auditing, and ORM performance.

## Learning objectives
- [ ] Explain entity lifecycle, persistence context, dirty checking, and flush behaviour.
- [ ] Model relationships and choose fetch strategies deliberately.
- [ ] Build repository queries using method derivation, JPQL, native SQL, specifications, and projections.
- [ ] Diagnose N+1 queries, stale updates, locking, and transaction-boundary issues.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Deep dive

Read the [deep dive](deep-dive.md) for Persistence-context states, dirty checking, N+1, relationship ownership, and concurrency.

## Topic map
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

## Practical labs
1. Extend Order Service with OrderLine and Customer relationships.
2. Reproduce and fix N+1 with fetch joins or entity graphs.
3. Add optimistic locking and test concurrent updates.
4. Implement a Specification-based filter with pagination.
5. Add Flyway migrations and disable automatic schema mutation in production profile.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
