# Spring Framework Core and IoC Container — Complete Theory Guide

> **Learning intent:** Explain how the container registers definitions, resolves dependencies, creates and post-processes beans, and manages their lifecycle.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

The IoC container owns object assembly. Application code declares what it needs through constructors and configuration; the container decides which implementation to provide and manages the resulting objects. Dependency injection is the practical technique; inversion of control is the broader design principle.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **BeanDefinition versus bean instance:** A BeanDefinition is metadata describing how an object should be created. A bean is the actual managed instance. One definition can have scope-specific instance behavior; a singleton is one instance per bean definition per container.
- **BeanFactory versus ApplicationContext:** BeanFactory is the foundational bean-creation and dependency-resolution contract. ApplicationContext adds application-level facilities such as events, resources, message resolution, and integration with environment abstractions.
- **Constructor injection:** Required dependencies appear in the constructor, making invalid states harder to construct and dependencies easy to test. Setter injection is appropriate for genuinely optional or reconfigurable collaborators; field injection hides dependencies and complicates isolated tests.
- **Candidate resolution:** When multiple beans satisfy a type, Spring uses qualifiers, primary candidates, names, and other resolution rules. `@Primary` is a default preference; `@Qualifier` expresses a narrower semantic choice.
- **Scopes and lifecycle:** Singleton and prototype are core scopes; web scopes require an active web context. A prototype injected once into a singleton is resolved when the singleton is created, not automatically on every later method call.
- **Post-processors and configuration:** BeanFactoryPostProcessor changes bean-definition metadata before ordinary bean instantiation. BeanPostProcessor can inspect or wrap bean instances around initialization; many annotation-driven features rely on infrastructure processors.

## 3. Runtime / execution model

During refresh, the context prepares its BeanFactory, registers configuration and infrastructure processors, parses configuration classes, scans components, and creates BeanDefinitions. Non-lazy singleton creation then resolves constructor dependencies, instantiates objects, populates properties, invokes aware callbacks, applies BeanPostProcessors before and after initialization, and registers destruction callbacks. This is a lifecycle sketch; exact callback ordering depends on infrastructure and bean type.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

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

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Prefer constructor injection for mandatory dependencies. Make bean creation explicit when the object is third-party, expensive, or needs custom configuration; use component scanning for application-owned components with straightforward wiring. Keep bean constructors side-effect-light because context startup may instantiate many singleton beans.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- NoUniqueBeanDefinitionException means the dependency graph has multiple candidates and no unambiguous selection; add a qualifier or explicit primary choice rather than relying on component naming accidents.
- A circular dependency usually indicates responsibilities are tangled. Break the cycle with a domain/application boundary or event, not a lazy annotation as the first fix.
- A prototype injected into a singleton does not become fresh per method call. Use ObjectProvider or a scoped proxy when repeated lookup is truly required.
- A @Transactional or @Async method may be called on `this`; self-invocation bypasses the proxy and therefore the interceptor.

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
