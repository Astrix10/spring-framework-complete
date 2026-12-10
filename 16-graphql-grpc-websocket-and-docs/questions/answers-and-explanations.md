# GraphQL, gRPC, WebSocket, and API Documentation — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. Why does GraphQL have an N+1 problem?

**Model answer**

A resolver for each parent may issue a separate query for its children. A batching/DataLoader mechanism groups keys into one query or bounded set of queries.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. What is a gRPC deadline?

**Model answer**

It is the time budget by which an RPC must complete. Propagating deadlines bounds resource usage and prevents downstream work from continuing after the caller no longer needs the result.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. How should Protobuf schemas evolve?

**Model answer**

Add optional/new fields compatibly, preserve field numbers and wire types, avoid changing field meaning, and never reuse deleted field numbers. Deploy producer/consumer versions with compatibility in mind.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. Is WebSocket authentication enough to authorize messages?

**Model answer**

No. A connection principal does not automatically authorize every destination or message. Enforce authorization for subscriptions and message operations as well.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. When would you choose REST over GraphQL?

**Model answer**

REST is a strong default for resource-oriented interoperable APIs and caching. GraphQL is justified when clients need flexible graph-shaped reads and the team can govern query complexity, schema evolution, and resolver efficiency.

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
