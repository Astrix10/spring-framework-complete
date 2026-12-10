# Spring JDBC and Transaction Management — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — Atomic bank transfer

**Problem:** Implement debit and credit with a single transaction and sufficient-funds condition.

**Reference approach:** Reference solution: use parameterized updates; assert exactly one affected row for each step; throw on either failure so both changes roll back. Test successful transfer, insufficient funds, and missing destination.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — REQUIRED versus REQUIRES_NEW

**Problem:** Make an outer service write a row and call an inner service with REQUIRES_NEW, then fail the outer transaction.

**Reference approach:** Reference solution: invoke the inner method through a separate proxied bean. Verify inner commit survives outer rollback and document the operational cost/connection usage.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — Rollback integration test

**Problem:** Force a business exception after the debit and prove the balances remain unchanged.

**Reference approach:** Reference solution: use a real database transaction test or service invocation; query persisted balances after exception. Avoid testing only a mocked JdbcClient.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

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

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
