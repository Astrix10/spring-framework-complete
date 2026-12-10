# Spring MVC and REST APIs — Theory

## Purpose

Understand the servlet-based request lifecycle, DispatcherServlet, controllers, handler mappings, argument resolution, message converters, REST API design, and error handling.

## Core concepts
- Servlet stack, DispatcherServlet, HandlerMapping, HandlerAdapter, ViewResolver
- @Controller, @RestController, @RequestMapping, composed mapping annotations
- Path variables, request parameters, headers, cookies, request bodies, model attributes
- HandlerMethodArgumentResolver and HttpMessageConverter concepts
- Jackson JSON mapping, content negotiation, consumes/produces
- DTO design, input validation, binding errors and method validation
- Exception handling: @ExceptionHandler, @ControllerAdvice, ProblemDetail
- REST semantics: safe/idempotent methods, status codes, resource naming, pagination
- CORS, caching headers, ETags, conditional requests, API versioning
- File upload/download, streaming responses, async request processing
- MockMvc and MVC slice tests

## Execution model

DispatcherServlet coordinates the MVC pipeline. It consults HandlerMappings to select a handler, obtains a HandlerAdapter, resolves method arguments, invokes the controller, processes return values through return-value handlers and message converters, applies exception resolvers, and writes the HTTP response.

## Design and implementation guidance

- Keep framework boundaries explicit and separate transport, application, domain, persistence, and integration responsibilities.
- Make failure behaviour visible: timeouts, retries, transaction boundaries, validation, and error contracts must be intentional.
- Keep configuration external and typed. Never store secrets in source control.
- Add tests at the boundary where behaviour matters, using real infrastructure where the infrastructure itself is under test.

## Common mistakes

- Treating an annotation as magic without understanding the container, proxy, lifecycle, or execution boundary behind it.
- Mixing dependency versions instead of using the compatible BOM or release train.
- Putting all business logic in controllers or repository interfaces.
- Assuming an in-memory test proves production database, broker, or cloud behaviour.
- Logging credentials, personal data, tokens, or untrusted prompts.

## Key takeaway

DispatcherServlet coordinates the MVC pipeline. It consults HandlerMappings to select a handler, obtains a HandlerAdapter, resolves method arguments, invokes the controller, processes return values through return-value handlers and message converters, applies exception resolvers, and writes the HTTP response.
