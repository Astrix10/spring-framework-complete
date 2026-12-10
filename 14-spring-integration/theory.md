# Spring Integration and Enterprise Integration Patterns — Complete Theory Guide

> **Learning intent:** Model integration as message movement through channels and endpoints, with clear routing, transformation, error, transaction, and concurrency behavior.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

Spring Integration turns an integration flow into explicit message-processing steps. A message carries payload and headers; channels connect endpoints. The topology is easier to reason about when each step has one responsibility and the error path is designed alongside the happy path.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Message and headers:** A message contains payload and metadata headers such as correlation ID, content type, and routing attributes. Keep headers bounded and avoid placing secrets in them.
- **Channel types:** DirectChannel invokes a subscriber in the sender's thread; QueueChannel buffers; PublishSubscribeChannel broadcasts; ExecutorChannel changes execution context and ordering assumptions.
- **EIP components:** Router chooses a destination, filter accepts/rejects, transformer changes representation, splitter creates messages, aggregator combines correlated messages, and service activator invokes business logic.
- **Error handling:** ErrorChannel routes failures, while retry advice/backoff and dead-letter handling decide whether work is retried or parked.
- **Adapters and polling:** Inbound/outbound adapters bridge file, HTTP, JDBC, AMQP, Kafka, and other systems. Poller frequency and max messages per poll affect load and latency.

## 3. Runtime / execution model

A producer sends a Message to a MessageChannel. A channel determines dispatch semantics (direct, publish-subscribe, queue, executor, and so on). An endpoint invokes a handler such as transformer, filter, router, splitter, aggregator, or service activator. Pollers trigger inbound sources; error channels and advice handle failures.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
@Configuration
@EnableIntegration
class FileImportFlow {
    @Bean
    IntegrationFlow importFiles(
            FileReadingMessageSource source,
            ImportService importService) {
        return IntegrationFlow.from(source, spec -> spec.poller(
                    Pollers.fixedDelay(Duration.ofSeconds(2))))
            .filter(File.class, file -> file.getName().endsWith(".csv"))
            .transform(File.class, file -> parseCsv(file))
            .handle(importService, "importRows")
            .get();
    }

    private List<ImportRow> parseCsv(File file) {
        // Parse with a CSV library; enforce size and schema limits.
        return List.of();
    }
}
```

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Use a direct channel for simple synchronous in-process flow; a queue/executor channel when buffering or asynchronous processing is required. Introduce an external broker when durability and cross-process delivery are required. Do not confuse an in-memory channel with durable messaging.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- An executor channel changes ordering and transaction context. Make ordering and idempotency explicit when moving to async dispatch.
- A splitter creates many messages and an aggregator waits for completion. Use correlation/release strategy and timeout to avoid leaks.
- A poller repeatedly reads the same file after crash. Use atomic file movement, idempotent import keys, and recovery folders.
- An error channel is configured but no one handles errors. Test failure propagation and ensure failed messages are observable and recoverable.

## 7. Testing strategy

Test at the boundary where the claim is made. Use a unit test for deterministic business rules; a Spring slice for framework binding/configuration; a full application test for wiring; and real infrastructure (typically Testcontainers or an equivalent controlled environment) when database, broker, or protocol semantics are part of the requirement. Include negative cases and failure paths, not only the happy path.

## 8. Production checklist

- [ ] Configuration is typed, validated, and externalized; secrets are not committed.
- [ ] Timeouts, retries, resource limits, and failure semantics are explicit where relevant.
- [ ] Logs/metrics/traces expose useful behavior without leaking payloads or credentials.
- [ ] Tests cover success, invalid input, missing resources, concurrency/failure, and boundary conditions.
- [ ] Dependency versions follow the repository's [version matrix](../VERSION-MATRIX.md) and official release-train compatibility.
- [ ] The design explains its consistency, idempotency, and recovery guarantees.

## 9. Self-check

Without looking at the code, explain the mental model, draw the execution path, identify two failure modes, and justify one alternative design. Then answer the questions in [answers and explanations](questions/answers-and-explanations.md).
