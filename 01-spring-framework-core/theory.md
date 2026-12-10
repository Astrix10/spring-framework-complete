# Spring Framework Core and IoC Container — Theory

## Purpose and place in the Spring ecosystem

Master the IoC container, bean creation and lifecycle, dependency injection, configuration metadata, application contexts, events, resources, conversion, validation, and SpEL.

## Core concepts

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

The container reads configuration metadata into bean definitions, resolves dependencies, creates objects, populates properties, applies aware callbacks and bean post-processors, initializes instances, and manages destruction callbacks. A singleton means one managed instance per bean definition per container—not one instance per JVM. Most annotation-driven features are implemented by infrastructure post-processors registered during context refresh.
