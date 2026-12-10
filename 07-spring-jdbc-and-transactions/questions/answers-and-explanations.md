# Spring JDBC and Transaction Management — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. What does REQUIRED mean?

**Model answer**

It joins the current transaction if one exists; otherwise it starts one. It is the common default for operations that should participate in the caller's unit of work.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. When would you use REQUIRES_NEW?

**Model answer**

When an operation must commit or roll back independently of the caller, such as certain audit/outbox metadata cases. It suspends the outer transaction and consumes another transactional resource, so use it carefully.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. What happens when a checked exception is thrown?

**Model answer**

Under the common default rollback rules, unchecked exceptions and errors trigger rollback; checked exceptions do not automatically do so. Configure `rollbackFor` when a checked exception must cause rollback.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. Why can @Transactional fail on a method call within the same class?

**Model answer**

The call uses `this` and bypasses the Spring proxy. The transaction interceptor is not invoked. Put the transactional boundary on a separate Spring bean or use TransactionTemplate.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. How do isolation and propagation differ?

**Model answer**

Propagation controls how a method participates in existing transactions. Isolation controls visibility/concurrency behavior of a transaction at the database level. They address different dimensions.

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
