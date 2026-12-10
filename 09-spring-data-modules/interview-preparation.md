# Spring Data Modules Beyond JPA — Interview Preparation

## Answer structure

1. **Definition:** state what the feature is and what problem it addresses.
2. **Mechanism:** describe the actual lifecycle, proxy, request, data, or messaging flow.
3. **Example:** give a short realistic use case and code-level detail.
4. **Trade-off:** name a limitation, failure mode, or alternative.
5. **Production check:** explain how you test, monitor, and secure it.

## Questions to practise aloud

1. What does Spring Data Commons provide?
2. How does Spring Data JDBC differ conceptually from JPA?
3. Why is MongoDB document modelling not relational modelling?
4. When is Redis a cache versus a primary data store?
5. What is a Cassandra partition key and why does it matter?
6. When should R2DBC be selected?
7. What risk exists when exposing repositories directly through Spring Data REST?

## Scenario prompt

Use Spring Data abstractions across relational, document, key-value, search, graph, and reactive data stores while respecting each store’s consistency and query model. Describe how you would apply this capability in a production service. Include architecture, failure handling, tests, observability, security, and upgrade considerations.
