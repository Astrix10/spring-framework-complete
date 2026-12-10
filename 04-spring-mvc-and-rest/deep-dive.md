# Spring MVC — Request Lifecycle and REST Boundaries

## 1. Request path
A typical servlet MVC request passes through:
1. Servlet filters (including Spring Security when configured).
2. `DispatcherServlet`.
3. Handler mapping and handler adapter selection.
4. Argument resolution and request-body conversion.
5. Controller invocation.
6. Return-value handling and message conversion.
7. Exception resolution and HTTP response writing.

## 2. Keep controllers narrow
Controllers translate HTTP concerns into application calls. They should not own complex business rules, persistence orchestration, retries, or authorization policies. Use request/response DTOs; do not expose JPA entities by default.

## 3. Binding and validation
- `@PathVariable` identifies a URI resource.
- `@RequestParam` represents query/form parameters.
- `@RequestHeader` reads a header.
- `@RequestBody` delegates conversion to an HttpMessageConverter.
- `@Valid` asks the validation provider to validate the bound object.

Validation proves only that input satisfies declared constraints. It does not prove stock availability, object ownership, or that concurrent state remains valid.

## 4. Error contracts
Use consistent Problem Details or a documented application error format. Avoid returning stack traces, SQL messages, internal class names, or secrets. Map domain failures intentionally to HTTP statuses.

## 5. HTTP semantics and idempotency
GET should be safe/idempotent; PUT is intended to be idempotent; DELETE is idempotent in effect; POST is not automatically idempotent. Use idempotency keys for retryable create/payment operations where required. 201 indicates creation, 202 accepted asynchronous work, and 204 success with no body.

## 6. Test strategy
Use MVC slice tests for binding, validation, status, serialization, and error mapping. Use full integration tests when filters, persistence, transaction boundaries, or app wiring are part of the behaviour.

## Official references
- [Spring MVC](https://docs.spring.io/spring-framework/reference/web/webmvc.html)
- [HTTP message conversion](https://docs.spring.io/spring-framework/reference/web/webmvc/message-converters.html)
- [Validation](https://docs.spring.io/spring-framework/reference/core/validation/beanvalidation.html)
