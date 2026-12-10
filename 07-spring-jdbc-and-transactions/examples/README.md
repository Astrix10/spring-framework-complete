# Spring JDBC and Transaction Management — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Atomic bank transfer

Implement debit and credit with a single transaction and sufficient-funds condition.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: use parameterized updates; assert exactly one affected row for each step; throw on either failure so both changes roll back. Test successful transfer, insufficient funds, and missing destination.

## Lab walkthrough 2 — REQUIRED versus REQUIRES_NEW

Make an outer service write a row and call an inner service with REQUIRES_NEW, then fail the outer transaction.

**Reference solution**

Reference solution: invoke the inner method through a separate proxied bean. Verify inner commit survives outer rollback and document the operational cost/connection usage.

## Lab walkthrough 3 — Rollback integration test

Force a business exception after the debit and prove the balances remain unchanged.

**Reference solution**

Reference solution: use a real database transaction test or service invocation; query persisted balances after exception. Avoid testing only a mocked JdbcClient.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
