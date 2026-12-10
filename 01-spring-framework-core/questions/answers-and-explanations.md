# Spring Framework Core and IoC Container — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. What is the difference between BeanFactoryPostProcessor and BeanPostProcessor?

**Model answer**

A BeanFactoryPostProcessor works on bean-definition metadata before ordinary beans are instantiated. A BeanPostProcessor receives bean instances before and after initialization and can wrap them, for example with proxies. Configuration-class processing is a definition-time concern; AOP proxy creation is an instance-level concern.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. When is a singleton created?

**Model answer**

By default, non-lazy singleton beans are eagerly created during context refresh. Lazy singleton beans are created on first required access. Singleton scope means one managed instance per bean definition per ApplicationContext, not a global JVM singleton.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. Why is constructor injection preferred?

**Model answer**

It makes required dependencies explicit, permits final fields, supports immutable design, and exposes dependency cycles at construction time. It also makes unit tests straightforward without reflection or a Spring context.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. What happens when two beans implement the same interface?

**Model answer**

Spring must resolve a unique candidate. `@Qualifier` narrows candidates semantically; `@Primary` chooses the default among otherwise eligible candidates. Avoid depending on accidental bean-name ordering.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. Why does a prototype injected into a singleton not refresh on every call?

**Model answer**

The dependency is resolved when the singleton is created, and the singleton retains that reference. Use ObjectProvider, a lookup method, or a scoped proxy if a new target is needed for each operation.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 6. How does Spring implement many annotation-driven features?

**Model answer**

Infrastructure processors inspect definitions and instances and register advisors/interceptors or other callbacks. AOP features often expose a proxy around the target; the annotation is metadata interpreted by this infrastructure, not a JVM keyword.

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
