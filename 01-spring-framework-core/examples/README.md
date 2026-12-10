# Spring Framework Core and IoC Container — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Notification strategy and constructor injection

Create `NotificationSender` with email and SMS implementations. Inject one explicitly using `@Qualifier("emailNotificationSender")`; keep the service unaware of concrete classes.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: define the interface, two stateless components, and a constructor-injected application service. A unit test passes a fake sender and verifies recipient/message. A context test verifies qualifier selection.

## Lab walkthrough 2 — @Bean versus component scanning

Register a third-party formatter through `@Bean`, then create an application-owned service with `@Component`. Compare the lifecycle and configuration responsibilities.

**Reference solution**

Reference solution: put third-party construction and custom arguments in `@Configuration`; annotate application classes with stereotypes. Assert each bean is present and that exactly one candidate is selected.

## Lab walkthrough 3 — Prototype lookup and domain event

Inject a prototype collaborator into a singleton, demonstrate that it is reused, then use ObjectProvider for fresh lookup. Publish an OrderPlaced event and test the listener.

**Reference solution**

Reference solution: call `provider.getObject()` per operation when a fresh instance is required. Publish events through ApplicationEventPublisher; make listeners idempotent and use transaction-aware event handling when the side effect must follow commit.

## Chapter example

```java
public interface NotificationSender {
    void send(String recipient, String message);
}

@Component
final class EmailNotificationSender implements NotificationSender {
    @Override
    public void send(String recipient, String message) {
        // Delegate to an email gateway in a real application.
    }
}

@Service
final class NotificationService {
    private final NotificationSender sender;

    NotificationService(NotificationSender sender) {
        this.sender = sender;
    }

    public void notify(String recipient, String message) {
        sender.send(recipient, message);
    }
}

@Configuration
class NotificationConfiguration {
    @Bean
    Clock applicationClock() {
        return Clock.systemUTC();
    }
}
```

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
