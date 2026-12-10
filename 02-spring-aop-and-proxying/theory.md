# Spring AOP and Proxy-Based Infrastructure — Theory

## Purpose

Understand cross-cutting concerns, proxy creation, advice, pointcuts, AspectJ annotations, proxy limitations, and the connection between AOP and transactions.

## Core concepts
- Join points, pointcuts, advice, aspects, weaving, and proxy terminology
- @Aspect, @Pointcut, @Before, @After, @AfterReturning, @AfterThrowing, @Around
- ProceedingJoinPoint, arguments, return values, ordering and exception semantics
- JDK interface proxies versus class-based proxies
- Proxy limitations, final methods/classes, self-invocation and bean boundaries
- Introduction to AspectJ compile-time and load-time weaving
- How @Transactional, @Async, @Cacheable, and method security use interceptors

## Execution model

Spring AOP is primarily runtime proxy-based. A caller invokes a proxy, which runs an interceptor chain and then delegates to the target. Advice only runs when invocation crosses the proxy boundary. A direct this.method() call bypasses the proxy, so annotations on that internal call are not automatically applied.

## Design and implementation guidance

- Keep framework boundaries explicit and separate transport, application, domain, persistence, and integration responsibilities.
- Make failure behaviour visible: timeouts, retries, transaction boundaries, validation, and error contracts must be intentional.
- Keep configuration external and typed. Never store secrets in source control.
- Add tests at the boundary where behaviour matters, using real infrastructure where the infrastructure itself is under test.

## Common mistakes

- Treating an annotation as magic without understanding the container, proxy, lifecycle, or execution boundary behind it.
- Mixing dependency versions instead of using the compatible BOM or release train.
- Putting all business logic in controllers or repository interfaces.
- Assuming an in-memory test proves production database, broker, or cloud behaviour.
- Logging credentials, personal data, tokens, or untrusted prompts.

## Key takeaway

Spring AOP is primarily runtime proxy-based. A caller invokes a proxy, which runs an interceptor chain and then delegates to the target. Advice only runs when invocation crosses the proxy boundary. A direct this.method() call bypasses the proxy, so annotations on that internal call are not automatically applied.
