# Chapter 07 — Spring JDBC and Transaction Management

**Stage:** Data access  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Use Spring JDBC abstractions and understand declarative transactions, transaction managers, propagation, isolation, rollback rules, and resource management.

## Learning objectives
- [ ] Use JdbcClient/JdbcTemplate and prepared parameters safely.
- [ ] Explain transaction boundaries, propagation, isolation, and rollback behaviour.
- [ ] Recognize proxy-based transaction limits and self-invocation issues.
- [ ] Choose between JDBC, JPA, and reactive data access.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Deep dive

Read the [deep dive](deep-dive.md) for transaction interceptor flow, propagation, rollback rules, and connection-pool boundaries.

## Topic map
- DataSource, connection pools, JdbcClient, JdbcTemplate, NamedParameterJdbcTemplate
- RowMapper, ResultSetExtractor, batch updates, generated keys and SQL exceptions
- DAO/repository patterns, SQL parameterization and resource lifecycle
- PlatformTransactionManager and TransactionDefinition
- @Transactional propagation: REQUIRED, REQUIRES_NEW, SUPPORTS, NOT_SUPPORTED, MANDATORY, NEVER, NESTED
- Isolation: READ_UNCOMMITTED, READ_COMMITTED, REPEATABLE_READ, SERIALIZABLE
- Rollback rules, checked versus unchecked exceptions, rollbackFor, noRollbackFor
- Read-only transactions, timeouts, transaction synchronization and transaction events
- Multiple transaction managers, JTA/distributed transaction caveats
- Testing transactions, test rollback and integration with connection pooling

## Practical labs
1. Implement a bank transfer with JdbcClient and explicit transaction boundaries.
2. Demonstrate REQUIRED versus REQUIRES_NEW with nested service calls.
3. Write an integration test proving rollback on a business exception.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
