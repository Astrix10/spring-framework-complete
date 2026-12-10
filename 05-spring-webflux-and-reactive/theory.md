# Spring WebFlux and Reactive Programming — Theory

## Purpose

Learn Reactor fundamentals, non-blocking request processing, reactive data access, backpressure, WebClient, and when reactive architecture is appropriate.

## Core concepts
- Reactive Streams contract, Publisher, Subscriber, Subscription, backpressure
- Project Reactor: Mono, Flux, operators, subscription and laziness
- Schedulers, event loops, bounded elastic, parallelism and blocking boundaries
- WebFlux annotated controllers and functional RouterFunction/HandlerFunction
- Reactive HTTP pipeline, codecs and DispatcherHandler
- WebClient request, response, filters, exchange strategies, timeout and retry
- Reactive repositories with R2DBC and reactive MongoDB
- Error handling, context propagation, cancellation, testing with StepVerifier
- MVC versus WebFlux decision criteria and mixed-stack interoperability

## Execution model

WebFlux is built around asynchronous non-blocking processing and Reactive Streams. A publisher does not perform useful work merely because it was declared; subscription drives execution. Backpressure lets downstream consumers signal demand. A blocking JDBC/JPA call on an event-loop thread can destroy the scalability benefits of the reactive stack.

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

WebFlux is built around asynchronous non-blocking processing and Reactive Streams. A publisher does not perform useful work merely because it was declared; subscription drives execution. Backpressure lets downstream consumers signal demand. A blocking JDBC/JPA call on an event-loop thread can destroy the scalability benefits of the reactive stack.
