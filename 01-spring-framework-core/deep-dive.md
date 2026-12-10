# Spring Core — Container Lifecycle and Dependency Resolution

## 1. The container manages an object graph
Spring first registers **bean definitions**: metadata describing what to instantiate, configure, and manage. The container resolves dependencies and controls lifecycle.

- **BeanFactory:** fundamental bean creation and lookup contract.
- **ApplicationContext:** adds events, resources, internationalization, Environment abstraction, and application integration.
- **BeanDefinition:** metadata describing class/factory method, scope, constructor arguments, properties, and lifecycle.
- **BeanFactoryPostProcessor:** modifies bean-definition metadata before ordinary beans are instantiated.
- **BeanPostProcessor:** inspects or wraps bean instances around initialization.

## 2. Simplified refresh and singleton-creation sequence
1. Register configuration sources and bean definitions.
2. Invoke factory post-processors.
3. Register bean post-processors.
4. Instantiate non-lazy singleton beans and resolve dependencies.
5. Apply relevant aware callbacks.
6. Run before-initialization post-processors.
7. Invoke initialization callbacks.
8. Run after-initialization post-processors; infrastructure may expose a proxy.
9. Publish refresh events and complete startup.

This is a learning model, not a promise that every custom context uses one identical call stack.

## 3. Constructor injection
```java
@Service
public class OrderPricingService {
    private final TaxPolicy taxPolicy;
    private final DiscountPolicy discountPolicy;

    public OrderPricingService(TaxPolicy taxPolicy, DiscountPolicy discountPolicy) {
        this.taxPolicy = taxPolicy;
        this.discountPolicy = discountPolicy;
    }
}
```

Required dependencies are visible, fields can be final, tests can instantiate the class without Spring, and missing collaborators fail during construction. A constructor with too many collaborators is a useful design signal.

When multiple beans implement an interface, use `@Primary` for a preferred candidate and `@Qualifier` to narrow a specific injection point. Use `ObjectProvider<T>` for genuinely deferred/optional access, not to hide required dependencies.

## 4. Scope is not object identity
- **singleton:** one managed instance per bean definition per container.
- **prototype:** a new instance per container lookup; destruction is not fully managed by Spring.
- **request/session/application/websocket:** web-aware scopes tied to the corresponding web context.

A prototype injected once into a singleton is resolved when that singleton is created. It does not become fresh on every method call. Use a provider, lookup method, or scoped proxy only when repeated resolution is actually needed.

## 5. Circular dependencies
Constructor-injected cycles cannot be resolved because each object requires the other before either finishes construction. Setter/field cycles may be resolvable in some cases, but often signal confused responsibilities. Consider extracting a third collaborator, publishing an event, or changing dependency direction.

## 6. AOP changes the reference consumers receive
After-initialization infrastructure can expose a proxy that wraps the target. Consumers may receive the proxy, not the raw object. This explains why transactions, caching, async, and method security have proxy-boundary rules.

## 7. Debugging checklist
1. Is the bean definition present?
2. Which configuration or scan registered it?
3. Are there multiple candidates?
4. Is the scope appropriate?
5. Is a post-processor wrapping the instance?
6. Does the failing call cross the proxy?
7. Did the context start with the intended profile and property sources?

## Official reference
- [Spring IoC Container](https://docs.spring.io/spring-framework/reference/core/beans.html)
- [Bean scopes](https://docs.spring.io/spring-framework/reference/core/beans/factory-scopes.html)
- [Container extension points](https://docs.spring.io/spring-framework/reference/core/beans/factory-extension.html)
