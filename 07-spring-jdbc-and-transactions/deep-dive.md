# Spring JDBC — Transactions and Resource Boundaries

## 1. JDBC abstractions
Spring JDBC reduces repetitive resource-management code while keeping SQL visible. `JdbcClient` and `JdbcTemplate` centralize exception translation and connection handling. Bind parameters; never concatenate untrusted input into SQL.

## 2. Transaction interceptor flow
1. Caller invokes the Spring proxy.
2. The transaction interceptor reads transaction attributes.
3. The transaction manager starts or joins a transaction.
4. The target method runs.
5. Normal return commits.
6. An exception follows configured rollback rules.
7. Bound resources are cleaned up.

Direct self-invocation (`this.someTransactionalMethod()`) normally bypasses the proxy. Imperative thread-bound transactions do not automatically cross arbitrary async tasks.

## 3. Propagation versus isolation
- **Propagation** describes participation in an existing transaction.
- **Isolation** describes which concurrent data anomalies the database prevents.

`REQUIRED` joins or creates. `REQUIRES_NEW` suspends the current transaction and creates another. `NESTED` depends on savepoint/manager support. State the atomicity requirement before choosing propagation.

## 4. Rollback rules
By default, unchecked exceptions and Errors cause rollback. Checked exceptions do not necessarily do so unless configured. Catching and swallowing an exception may prevent rollback unless the transaction is marked rollback-only.

## 5. Pooling and timeouts
A transaction holds resources while active. Slow remote calls inside a DB transaction increase lock duration and pool pressure. Keep transactions around database units of work; coordinate distributed workflows with outbox/saga patterns.

## 6. Testing
Use the database engine whose behaviour matters. H2 is useful for fast learning but cannot prove PostgreSQL-specific SQL, locking, plans, or migrations.

## Official references
- [Spring JDBC](https://docs.spring.io/spring-framework/reference/data-access/jdbc.html)
- [Transaction management](https://docs.spring.io/spring-framework/reference/data-access/transaction.html)
