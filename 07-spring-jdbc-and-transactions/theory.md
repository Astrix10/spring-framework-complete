# Spring JDBC and Transaction Management — Complete Theory Guide

> **Learning intent:** Use JDBC safely and reason about transaction interception, propagation, isolation, rollback, and resource boundaries.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

A database transaction is a unit of work on a transactional resource. Spring coordinates the transaction boundary; the database enforces isolation and commit semantics. `@Transactional` is not a distributed transaction and usually relies on proxy interception and a thread-bound resource context.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **JdbcClient and JdbcTemplate:** These abstractions manage JDBC resource acquisition/release and translate SQLExceptions. Use parameter binding rather than SQL string concatenation.
- **Row mapping and batch updates:** RowMapper maps one row; ResultSetExtractor handles the whole result set. Batch updates reduce round trips but require careful batch-size and error handling.
- **Propagation:** REQUIRED joins or starts a transaction; REQUIRES_NEW suspends an existing one and starts a separate transaction; NESTED uses savepoint semantics when supported. Other modes change whether a transaction is required or forbidden.
- **Isolation:** Isolation defines visibility/concurrency guarantees such as dirty reads, non-repeatable reads, and phantoms. Actual guarantees and behavior depend on the database engine.
- **Rollback rules and pool sizing:** Unchecked exceptions normally trigger rollback by default; checked exceptions need explicit rule when rollback is required. Long transactions hold connections and locks, increasing pool pressure.

## 3. Runtime / execution model

A call enters a transactional proxy, which asks the configured transaction manager to begin or join a transaction. The manager binds a connection/resource to the execution context. JdbcClient/JdbcTemplate obtains that transactional connection, executes parameterized SQL, and returns. On success the interceptor commits; on eligible failure it rolls back according to rollback rules. Self-invocation can bypass the interceptor.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
@Service
class TransferService {
    private final JdbcClient jdbc;

    TransferService(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public void transfer(long fromId, long toId, BigDecimal amount) {
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
        int debited = jdbc.sql("""
            update account
               set balance = balance - :amount
             where id = :id and balance >= :amount
            """)
            .param("amount", amount).param("id", fromId)
            .update();
        if (debited != 1) throw new InsufficientFundsException();

        int credited = jdbc.sql("""
            update account set balance = balance + :amount where id = :id
            """)
            .param("amount", amount).param("id", toId)
            .update();
        if (credited != 1) throw new AccountNotFoundException();
    }
}
```

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Put the transaction around a meaningful business operation, not a controller method or an arbitrary repository call. Keep network calls and long user interactions outside database transactions. For cross-service workflows use an outbox/saga or another explicit distributed consistency pattern rather than assuming a local transaction spans services.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- Self-invocation means the transactional proxy is not entered. Place the operation on a separate bean or use TransactionTemplate deliberately.
- A checked exception does not roll back by default in the common default rule. Specify rollbackFor when business semantics require it.
- A REQUIRES_NEW operation can exhaust the pool when many outer transactions retain connections. Model pool capacity and transaction duration.
- A read-modify-write sequence loses updates under concurrency. Use conditional SQL, optimistic version columns, or appropriate locking.

## 7. Testing strategy

Test at the boundary where the claim is made. Use a unit test for deterministic business rules; a Spring slice for framework binding/configuration; a full application test for wiring; and real infrastructure (typically Testcontainers or an equivalent controlled environment) when database, broker, or protocol semantics are part of the requirement. Include negative cases and failure paths, not only the happy path.

## 8. Production checklist

- [ ] Configuration is typed, validated, and externalized; secrets are not committed.
- [ ] Timeouts, retries, resource limits, and failure semantics are explicit where relevant.
- [ ] Logs/metrics/traces expose useful behavior without leaking payloads or credentials.
- [ ] Tests cover success, invalid input, missing resources, concurrency/failure, and boundary conditions.
- [ ] Dependency versions follow the repository's [version matrix](../VERSION-MATRIX.md) and official release-train compatibility.
- [ ] The design explains its consistency, idempotency, and recovery guarantees.

## 9. Self-check

Without looking at the code, explain the mental model, draw the execution path, identify two failure modes, and justify one alternative design. Then answer the questions in [answers and explanations](questions/answers-and-explanations.md).
