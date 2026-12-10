# Chapter 04 — Spring MVC and REST APIs

**Stage:** Web  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Understand the servlet-based request lifecycle, DispatcherServlet, controllers, handler mappings, argument resolution, message converters, REST API design, and error handling.

## Learning objectives
- [ ] Trace an HTTP request through the DispatcherServlet and MVC infrastructure.
- [ ] Design REST endpoints using DTOs, validation, status codes, pagination, and content negotiation.
- [ ] Implement controller advice and consistent error representations.
- [ ] Test MVC endpoints independently and in full application contexts.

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

## Practical labs
1. Add list/create/get endpoints to the Order Service.
2. Return validation errors as ProblemDetail responses.
3. Add pagination, filtering, and sorting.
4. Write MockMvc tests for success and failure cases.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
