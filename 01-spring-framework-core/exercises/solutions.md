# Spring Framework Core and IoC Container — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — Notification strategy and constructor injection

**Problem:** Create `NotificationSender` with email and SMS implementations. Inject one explicitly using `@Qualifier("emailNotificationSender")`; keep the service unaware of concrete classes.

**Reference approach:** Reference solution: define the interface, two stateless components, and a constructor-injected application service. A unit test passes a fake sender and verifies recipient/message. A context test verifies qualifier selection.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — @Bean versus component scanning

**Problem:** Register a third-party formatter through `@Bean`, then create an application-owned service with `@Component`. Compare the lifecycle and configuration responsibilities.

**Reference approach:** Reference solution: put third-party construction and custom arguments in `@Configuration`; annotate application classes with stereotypes. Assert each bean is present and that exactly one candidate is selected.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — Prototype lookup and domain event

**Problem:** Inject a prototype collaborator into a singleton, demonstrate that it is reused, then use ObjectProvider for fresh lookup. Publish an OrderPlaced event and test the listener.

**Reference approach:** Reference solution: call `provider.getObject()` per operation when a fresh instance is required. Publish events through ApplicationEventPublisher; make listeners idempotent and use transaction-aware event handling when the side effect must follow commit.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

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

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
