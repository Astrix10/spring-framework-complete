# Spring Modulith and Modular Monolith Architecture — Theory

## Purpose

Build well-structured Spring Boot applications with explicit module boundaries, domain events, verification, documentation, and integration testing.

## Core concepts
- Modular monoliths, bounded contexts and domain-driven design basics
- Spring Modulith module detection and allowed dependencies
- ApplicationModule, module interfaces and named interfaces
- Module dependency verification and cycle detection
- Application events, event publication registry and transactional event patterns
- Module integration tests and documentation generation
- Boundary enforcement, shared kernel and anti-corruption layers
- When to extract a module into a microservice

## Execution model

Spring Modulith inspects the application structure and verifies module relationships. It helps turn architectural intent into executable checks. Events can decouple module interactions, but event publication reliability, transaction boundaries, and duplicate handling remain explicit design concerns.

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

Spring Modulith inspects the application structure and verifies module relationships. It helps turn architectural intent into executable checks. Events can decouple module interactions, but event publication reliability, transaction boundaries, and duplicate handling remain explicit design concerns.
