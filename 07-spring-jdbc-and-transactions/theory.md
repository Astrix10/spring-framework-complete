# Spring JDBC and Transaction Management — Theory

## Purpose

Use Spring JDBC abstractions and understand declarative transactions, transaction managers, propagation, isolation, rollback rules, and resource management.

## Core concepts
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

## Execution model

Declarative transaction management typically uses an AOP interceptor. It obtains or joins a transaction through the configured transaction manager, invokes the target method, and commits or rolls back according to the outcome and rollback rules. Thread-bound transactions do not automatically cross arbitrary asynchronous execution boundaries.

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

Declarative transaction management typically uses an AOP interceptor. It obtains or joins a transaction through the configured transaction manager, invokes the target method, and commits or rolls back according to the outcome and rollback rules. Thread-bound transactions do not automatically cross arbitrary asynchronous execution boundaries.
