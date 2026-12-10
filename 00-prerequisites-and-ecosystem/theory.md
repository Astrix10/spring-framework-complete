# Prerequisites and the Spring Ecosystem — Theory

## Purpose and place in the Spring ecosystem

Prepare the Java, HTTP, SQL, testing, build, and dependency-management foundations; understand how the Spring Framework differs from the broader Spring portfolio.

## Core concepts

- Java 21 language and JVM essentials
- Maven lifecycle, POM, dependency scopes, plugins, wrapper, BOM and dependency mediation
- HTTP methods, status codes, headers, JSON, REST, cookies, and TLS
- SQL, indexes, transactions, isolation, and connection pooling
- JUnit 5, Mockito, test pyramid, Git, Docker, environment variables
- Spring Framework versus Spring portfolio: framework modules and separately released projects

## Design and implementation guidance

- Prefer the smallest Spring abstraction that solves the problem; do not add an ecosystem project because it is fashionable.
- Keep framework boundaries explicit. Separate transport, application, domain, persistence, and integration responsibilities.
- Make failure behaviour visible: timeouts, retries, transaction boundaries, validation, and error contracts must be intentional.
- Keep configuration external and typed. Never store secrets in source control.
- Add tests at the boundary where behaviour matters, using real infrastructure where the infrastructure itself is under test.

## Common mistakes

- Treating an annotation as magic without understanding the container, proxy, lifecycle, or execution boundary behind it.
- Mixing dependency versions instead of using the compatible BOM or release train.
- Putting all business logic in controllers or repository interfaces.
- Assuming a local in-memory test proves production database, broker, or cloud behaviour.
- Logging credentials, personal data, tokens, or untrusted prompts.

## Key takeaway

Spring is not one monolithic library. The Framework supplies core container, AOP, data-access, web, messaging, and test infrastructure. Boot builds an opinionated application experience on top of the Framework. Spring Data, Security, Cloud, AI, Batch, Integration, and other projects extend the ecosystem with their own release trains and compatibility rules.
