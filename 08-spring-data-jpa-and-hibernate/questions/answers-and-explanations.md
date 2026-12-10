# Spring Data JPA and Hibernate — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. What is the persistence context?

**Model answer**

It is the EntityManager's unit-of-work context that manages entity identity and change tracking. It ensures one managed instance per persistent identity in that context and detects changes for synchronization.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. What is the difference between flush and commit?

**Model answer**

Flush sends pending changes as SQL to the database within the current transaction. Commit finalizes the transaction. A flush can happen before commit and may surface constraint violations while rollback is still possible.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. How do you fix N+1?

**Model answer**

First measure query count and identify the access path. Then choose a DTO projection, fetch join, entity graph, or batch fetch suited to the use case. Avoid changing every relationship to EAGER globally.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. What is the owning side of a relationship?

**Model answer**

The owning side controls the database relationship mapping, such as the foreign-key column. The inverse side uses mappedBy. Updating only the inverse collection may not update the relationship in the database.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. How does @Version prevent lost updates?

**Model answer**

The provider includes the version value in the update predicate and increments it. If another transaction changed the row first, the update affects no row and an optimistic-lock exception is raised.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.


## Scenario questions

1. **Production incident:** A feature based on this chapter starts failing after deployment. What evidence would you gather first, and which execution boundary would you inspect?
2. **Scale:** Traffic increases by an order of magnitude. Which resource becomes the likely bottleneck, and how would you verify it?
3. **Correctness:** A request/message may be repeated after a timeout or crash. How do you preserve correctness?
4. **Design review:** What simpler alternative could meet the same requirement, and what would justify choosing the more complex Spring capability?

## Interview scoring rubric

- **2 points — Definition:** correct concept and responsibility.
- **2 points — Mechanism:** accurately describes lifecycle/request/data flow.
- **2 points — Example:** uses a credible code or production example.
- **2 points — Failure mode:** identifies a realistic edge case and mitigation.
- **2 points — Trade-off:** compares alternatives and explains why the chosen approach fits.

Target: 8/10 or higher, with no critical correctness gap.
