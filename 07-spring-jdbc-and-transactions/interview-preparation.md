# Spring JDBC and Transaction Management — Interview Preparation

## Answer structure

1. **Definition:** state what the feature is and what problem it addresses.
2. **Mechanism:** describe the actual lifecycle, proxy, request, data, or messaging flow.
3. **Example:** give a short realistic use case and code-level detail.
4. **Trade-off:** name a limitation, failure mode, or alternative.
5. **Production check:** explain how you test, monitor, and secure it.

## Questions to practise aloud

1. What does @Transactional actually do?
2. What is the default propagation behaviour?
3. When would you use REQUIRES_NEW?
4. Why might a checked exception not trigger rollback by default?
5. What is the difference between isolation and propagation?
6. Why does @Transactional fail on self-invocation?
7. Can a transaction span two independent databases automatically?

## Scenario prompt

Use Spring JDBC abstractions and understand declarative transactions, transaction managers, propagation, isolation, rollback rules, and resource management. Describe how you would apply this capability in a production service. Include architecture, failure handling, tests, observability, security, and upgrade considerations.
