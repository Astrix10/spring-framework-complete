# Spring Glossary

| Term | Meaning |
|---|---|
| IoC | Inversion of Control: framework/container manages object assembly and lifecycle. |
| DI | Dependency Injection: collaborators are supplied to an object rather than constructed by it. |
| Bean | An object created, configured, and managed by a Spring IoC container. |
| ApplicationContext | The central container interface with bean management and additional application services. |
| BeanPostProcessor | Infrastructure callback that can customize a bean before/after initialization. |
| AOP proxy | A proxy that applies interceptor/advice behaviour around method calls. |
| Auto-configuration | Conditional configuration that supplies defaults when matching conditions exist. |
| Starter | A curated dependency descriptor for a capability. |
| BOM | Bill of Materials: central dependency version management. |
| Persistence context | JPA unit-of-work context tracking managed entities. |
| Dirty checking | ORM detection of modifications to managed entity state. |
| N+1 | Query pattern where one query is followed by one query per returned parent/row. |
| Security filter chain | Ordered servlet filters that establish security context and enforce policies. |
| Release train | Coordinated Spring Cloud release line with a published Boot compatibility mapping. |
| Reactor | Reactive Streams implementation used by Spring WebFlux and related APIs. |
| Backpressure | Mechanism allowing a consumer to control demand for emitted items. |
| Outbox | Pattern that atomically stores business state and an event record for later publication. |
| RAG | Retrieval-Augmented Generation: retrieve external context and provide it to a model during generation. |
| Embedding | Vector representation of content used for similarity and semantic retrieval. |
| MCP | Model Context Protocol for connecting AI applications with tools and contextual resources. |
| Advisor | Spring AI abstraction for cross-cutting request/response transformations around model interactions. |
