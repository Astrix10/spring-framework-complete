# Spring AOP and Proxy-Based Infrastructure — Interview Preparation

## Answer structure

1. **Definition:** state what the feature is and what problem it addresses.
2. **Mechanism:** describe the actual lifecycle, proxy, request, data, or messaging flow.
3. **Example:** give a short realistic use case and code-level detail.
4. **Trade-off:** name a limitation, failure mode, or alternative.
5. **Production check:** explain how you test, monitor, and secure it.

## Questions to practise aloud

1. What is a join point in Spring AOP?
2. How is a pointcut different from advice?
3. What does @Around advice allow that @Before does not?
4. When does Spring use a JDK dynamic proxy?
5. Why does self-invocation bypass proxy advice?
6. Can a final class be subclass-proxied?
7. How is @Transactional related to AOP?
8. What risks come with logging method arguments in an aspect?

## Scenario prompt

Understand cross-cutting concerns, proxy creation, advice, pointcuts, AspectJ annotations, proxy limitations, and the connection between AOP and transactions. Describe how you would apply this capability in a production service. Include architecture, failure handling, tests, observability, security, and upgrade considerations.
