# Chapter 01 — Spring Framework Core and IoC Container

**Stage:** Core framework  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Master the IoC container, bean creation and lifecycle, dependency injection, configuration metadata, application contexts, events, resources, conversion, validation, and SpEL.

## Learning objectives
- [ ] Explain IoC, DI, BeanFactory, ApplicationContext, and the bean-definition model.
- [ ] Configure beans using component scanning, stereotypes, Java configuration, and explicit bean methods.
- [ ] Reason about constructors, qualifiers, primary candidates, optional dependencies, scopes, and lifecycle callbacks.
- [ ] Use environment properties, profiles, events, resources, type conversion, validation, and SpEL responsibly.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Deep dive

Read the [deep dive](deep-dive.md) for DispatcherServlet request flow, validation boundaries, HTTP semantics, and error contracts.

## Topic map
- IoC and dependency injection: constructor, setter, and field injection trade-offs
- BeanFactory, ApplicationContext, BeanDefinition, BeanFactoryPostProcessor, BeanPostProcessor
- Component scanning: @Component, @Service, @Repository, @Controller, @Configuration
- Java config: @Configuration, @Bean, @Import, @ImportResource, conditional registration
- Dependency resolution: constructor selection, @Primary, @Qualifier, ObjectProvider, Optional, collections
- Bean scopes: singleton, prototype, request, session, application, websocket, custom scopes
- Lifecycle: instantiation, dependency population, aware callbacks, post-processors, init, destruction
- Circular dependencies, lazy initialization, FactoryBean, scoped proxies
- Environment, PropertySource, @Value, @ConfigurationProperties, profiles
- Application events, listeners, publication ordering, asynchronous listeners
- Resource abstraction, ResourceLoader, i18n MessageSource
- Type conversion, Formatter, DataBinder, validation, SpEL
- ApplicationContext hierarchy and startup/shutdown events

## Practical labs
1. Build a notification service with constructor injection and two implementations.
2. Use @Configuration and @Bean, then replace them with component scanning and compare.
3. Demonstrate singleton versus prototype scope and observe injected prototype behaviour.
4. Add a profile-specific DataSource configuration.
5. Publish a domain event and test a listener.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
