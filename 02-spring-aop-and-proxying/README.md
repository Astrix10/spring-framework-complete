# Chapter 02 — Spring AOP and Proxy-Based Infrastructure

**Stage:** Core framework  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Understand cross-cutting concerns, proxy creation, advice, pointcuts, AspectJ annotations, proxy limitations, and the connection between AOP and transactions.

## Learning objectives
- [ ] Identify cross-cutting concerns and explain why proxy-based AOP exists.
- [ ] Write aspects using pointcuts, advice, and join-point context.
- [ ] Explain JDK dynamic proxies, class-based proxies, self-invocation, and proxy boundaries.
- [ ] Debug common transaction, caching, security, and async proxy surprises.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
- Join points, pointcuts, advice, aspects, weaving, and proxy terminology
- @Aspect, @Pointcut, @Before, @After, @AfterReturning, @AfterThrowing, @Around
- ProceedingJoinPoint, arguments, return values, ordering and exception semantics
- JDK interface proxies versus class-based proxies
- Proxy limitations, final methods/classes, self-invocation and bean boundaries
- Introduction to AspectJ compile-time and load-time weaving
- How @Transactional, @Async, @Cacheable, and method security use interceptors

## Practical labs
1. Create a timing aspect for service methods.
2. Add an audit aspect that records method inputs without logging secrets.
3. Reproduce self-invocation and repair the design by extracting a separate bean.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
