# Chapter 09 — Spring Data Modules Beyond JPA

**Stage:** Data access  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Use Spring Data abstractions across relational, document, key-value, search, graph, and reactive data stores while respecting each store’s consistency and query model.

## Learning objectives
- [ ] Compare Spring Data repository abstractions and store-specific capabilities.
- [ ] Model data for MongoDB, Redis, Elasticsearch, Cassandra, Neo4j, and R2DBC.
- [ ] Choose a store based on consistency, access patterns, and operational needs.
- [ ] Avoid assuming JPA semantics apply to every repository implementation.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
- Spring Data Commons: repository abstraction, paging, sorting, auditing, domain events
- Spring Data JDBC: aggregate-oriented persistence and mapping
- Spring Data MongoDB: documents, mapping, template, indexes, transactions and change streams
- Spring Data Redis: key design, TTL, serialization, cache and stream support
- Spring Data Elasticsearch: mapping, analyzers, indexing, search and aggregations
- Spring Data Cassandra: partition keys, clustering, query-first modelling and consistency
- Spring Data Neo4j: nodes, relationships, graph queries and mapping
- Spring Data R2DBC: reactive repositories, mapping and transaction context
- Spring Data REST: repository exposure, projections, events and security risks
- Other stores: LDAP, Couchbase, KeyValue, REST and store extensions

## Practical labs
1. Implement the same customer lookup using JPA and MongoDB and compare modelling choices.
2. Use Redis for cache-aside with TTL and explicit invalidation.
3. Create an Elasticsearch search endpoint with analyzers and paging.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
