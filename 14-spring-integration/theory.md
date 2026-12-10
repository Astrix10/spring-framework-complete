# Spring Integration and Enterprise Integration Patterns — Theory

## Purpose

Connect heterogeneous systems using channels, endpoints, routers, filters, transformers, gateways, adapters, and enterprise integration patterns.

## Core concepts
- Message, MessageChannel, MessageHeaders, MessageBuilder
- Direct, PublishSubscribe, Queue, Executor, Priority and Rendezvous channels
- Service Activator, Transformer, Filter, Router, Splitter, Aggregator, Resequencer
- Messaging Gateway and request/reply patterns
- ErrorChannel, error flow, retry advice and idempotent receiver
- File, FTP/SFTP, HTTP, JDBC, JMS, AMQP and Kafka adapters
- Pollers, scheduling, transactions, concurrency and ordering
- Enterprise Integration Patterns and flow observability

## Execution model

Spring Integration models an integration pipeline as messages moving through channels and message endpoints. Endpoint behaviour is configured declaratively or through the Java DSL. Channel choice affects synchronous versus asynchronous dispatch, competing consumers, ordering, and backpressure characteristics.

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

Spring Integration models an integration pipeline as messages moving through channels and message endpoints. Endpoint behaviour is configured declaratively or through the Java DSL. Channel choice affects synchronous versus asynchronous dispatch, competing consumers, ordering, and backpressure characteristics.
