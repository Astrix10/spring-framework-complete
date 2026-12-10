# Spring Data Modules Beyond JPA — Theory

## Purpose

Use Spring Data abstractions across relational, document, key-value, search, graph, and reactive data stores while respecting each store’s consistency and query model.

## Core concepts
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

## Execution model

Spring Data Commons provides shared repository abstractions, while each store module supplies mapping metadata, query execution, templates, and store-specific operations. A repository method can look similar across stores while having materially different consistency, transaction, indexing, and query-cost behaviour.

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

Spring Data Commons provides shared repository abstractions, while each store module supplies mapping metadata, query execution, templates, and store-specific operations. A repository method can look similar across stores while having materially different consistency, transaction, indexing, and query-cost behaviour.
