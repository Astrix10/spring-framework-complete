# Spring Interview Preparation and System Design — Theory

## Purpose

Turn conceptual knowledge into clear explanations, code walkthroughs, debugging ability, and architecture decisions for SDE-2/SDE-3 interviews.

## Core concepts
- Spring Core, bean lifecycle, scopes, DI and proxy mechanics
- Boot auto-configuration, configuration precedence and starters
- MVC request lifecycle, validation and exception design
- Transactions, JPA persistence context, N+1 and concurrency control
- Security filter chain, OAuth2 and JWT validation
- Cloud discovery, gateway, circuit breaker, messaging and contracts
- AI integration, RAG, evaluation, prompt safety and tool authorization
- System design: order management, payment, inventory, notification and audit services
- Distributed transactions, saga, outbox, idempotency and eventual consistency
- Debugging: startup failures, bean cycles, 401/403, lazy loading, pool exhaustion, lag and timeouts

## Execution model

Interview answers should connect API-level behaviour to the mechanism underneath, then state a design trade-off. For example: explain @Transactional by describing the proxy/interceptor boundary, transaction manager, rollback rules, and self-invocation limitation before discussing where the transaction should live.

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

Interview answers should connect API-level behaviour to the mechanism underneath, then state a design trade-off. For example: explain @Transactional by describing the proxy/interceptor boundary, transaction manager, rollback rules, and self-invocation limitation before discussing where the transaction should live.
