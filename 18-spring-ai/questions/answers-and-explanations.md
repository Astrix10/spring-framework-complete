# Spring AI — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. What is the difference between RAG and fine-tuning?

**Model answer**

RAG retrieves external context at request time and grounds generation in current/private knowledge. Fine-tuning changes model parameters for behavior/style/task patterns; it is not the default mechanism for frequently changing knowledge.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. Why must tenant filtering happen before prompt construction?

**Model answer**

Once another tenant's content enters the prompt, it may be exposed in model output or logs. Authorization must constrain retrieval before data reaches the model, not rely on prompt instructions.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. How do you evaluate RAG quality?

**Model answer**

Use a representative dataset with expected source evidence and answers. Measure retrieval recall/precision, answer faithfulness, citation correctness, latency, and cost; use human review for ambiguous cases.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. Can an LLM tool call be trusted?

**Model answer**

No. Treat it as untrusted input requesting a privileged action. Validate schema, authenticate the caller, authorize the action, enforce limits/idempotency, and audit execution.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. How do you prevent prompt injection?

**Model answer**

Treat user/retrieved content as data, not trusted instruction; isolate system policy, restrict tools and permissions, filter retrieval, validate outputs, and test adversarial inputs. No single prompt string is a complete defense.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 6. Why bound agent loops?

**Model answer**

Unbounded loops can create runaway latency, cost, repeated tool actions, and denial-of-service exposure. Limit iterations, tokens, wall-clock time, tool permissions, and approval points.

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
