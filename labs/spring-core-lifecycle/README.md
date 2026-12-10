# Spring Core Lifecycle Lab

A runnable Spring Boot application demonstrating:

1. Constructor injection and qualifier-based selection between multiple implementations.
2. Singleton and prototype scopes, including fresh prototype lookup through `ObjectProvider`.
3. Synchronous application event publication and listener invocation.

This is the executable companion for [Chapter 01 — Spring Core](../../01-spring-framework-core/STUDY-GUIDE.md). It uses Java 21 and the repository's Spring Boot 4.2.0 baseline.

## Run

```bash
cd labs/spring-core-lifecycle
mvn --batch-mode verify
mvn spring-boot:run
```

## What to inspect

| Class | Concept |
|---|---|
| `NotificationSender`, `EmailNotificationSender`, `SmsNotificationSender` | Interface-based programming and component scanning |
| `NotificationService` | Constructor injection and `@Qualifier` |
| `PrototypeWorker` | Prototype scope |
| `PrototypeWorkerFactory` | Repeated prototype lookup with `ObjectProvider` |
| `OrderEventPublisher`, `OrderPlacedListener` | Application event publication and handling |
| `SpringCoreLifecycleApplicationTests` | Container-level behavior tests |

## Expected test evidence

- The notification service receives the email sender even though two beans implement the same interface.
- Repeated lookup of the singleton service returns the same managed object.
- Repeated calls to the prototype factory return distinct worker instances.
- Publishing an `OrderPlaced` event synchronously invokes the registered listener.

## Experiments

1. Remove `@Qualifier` from `NotificationService`; observe the ambiguous dependency startup failure.
2. Change `PrototypeWorker` to singleton scope; observe the prototype test fail.
3. Inject `PrototypeWorker` directly into a singleton and compare it with `ObjectProvider`.
4. Add a second event listener and verify that the publisher does not depend on either listener's concrete class.

## Important boundary

Prototype scope controls creation when the container is asked for a prototype. Injecting one prototype into a singleton resolves it once when the singleton is created; it does not produce a new instance per method call. Use `ObjectProvider` when repeated lookup is part of the design.

Application events are synchronous by default in this lab. They are in-process notifications, not durable broker messages. For durable post-commit publication, study the transactional outbox pattern in [Chapter 13 — Messaging](../../13-messaging-kafka-amqp-pulsar/STUDY-GUIDE.md).
