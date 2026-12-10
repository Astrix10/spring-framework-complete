# Spring MVC and REST APIs — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. What happens after DispatcherServlet receives a request?

**Model answer**

It asks HandlerMappings for a handler, obtains a HandlerAdapter, resolves method arguments, invokes the handler, processes its return value, applies message conversion, and writes the response. Exceptions may be handled by configured HandlerExceptionResolvers or ControllerAdvice.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. What is the difference between @Controller and @RestController?

**Model answer**

`@RestController` is effectively `@Controller` plus response-body semantics for handler methods. `@Controller` is commonly used where view resolution is involved or where individual methods explicitly select response-body behavior.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. How does @RequestBody become a Java object?

**Model answer**

A HandlerMethod argument resolver delegates body reading to an HttpMessageConverter selected from content type and target type. For JSON, a JSON converter delegates to the configured mapper.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. When should an API return 201 versus 202?

**Model answer**

201 means a resource has been created and should generally include its resource location. 202 means processing has been accepted but is not complete; clients need a way to observe eventual status.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. How do you test a controller without booting the full application?

**Model answer**

Use an MVC test slice such as WebMvcTest with the relevant MVC infrastructure and mocked collaborators. Exercise actual request mapping, serialization, validation, and exception conversion; use a full integration test for persistence wiring.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.


## Scenario questions

1. **Production incident:** A feature based on this chapter starts failing after deployment. What evidence would you gather first, and which execution boundary would you inspect?
2. **Scale:** Traffic increases by an order of magnitude. Which resource becomes the likely bottleneck, and how would you verify it?
3. **Correctness:** A request/message may be repeated after a timeout or crash. How do you preserve correctness?
4. **Design review:** What simpler alternative could meet the same requirement, and what would justify choosing the more complex Spring capability?

## Interview scoring rubric

- **2 points — Definition:** correct concept and responsibility.
- **2 points — Mechanism:** accurately describes lifecycle/request/data flow.
- **2 points — Example:** uses a credible code or production example.
- **2 points — Failure mode:** identifies a realistic edge case and mitigation.
- **2 points — Trade-off:** compares alternatives and explains why the chosen approach fits.

Target: 8/10 or higher, with no critical correctness gap.
