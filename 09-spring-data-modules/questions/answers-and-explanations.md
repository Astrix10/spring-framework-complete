# Spring Data Modules Beyond JPA — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. Does Spring Data make all stores interchangeable?

**Model answer**

No. It standardizes some repository and mapping patterns, but query models, transactions, consistency, indexing, and operational guarantees are store-specific.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. How would you design Redis cache keys?

**Model answer**

Include the resource identifier and every scope affecting the value, such as tenant, locale, or authorization view. Use a stable namespace/version and avoid storing sensitive data unnecessarily.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. Why is Elasticsearch not usually the source of truth?

**Model answer**

It is optimized for search and may expose refresh lag or reindexing concerns. It is often a derived index fed from a transactional source of truth.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. When is R2DBC appropriate?

**Model answer**

When reactive composition and non-blocking relational I/O provide measurable value and the application can use reactive semantics end to end. It is not automatically faster or simpler than JDBC.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. What is query-first modelling in Cassandra?

**Model answer**

The schema is designed around the known queries and partitioning requirements rather than normalized relational entities. Partition keys, clustering order, and data distribution drive model correctness and performance.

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
