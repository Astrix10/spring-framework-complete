# Validation, Binding, and API Error Contracts — Interview Preparation

## Answer structure

1. **Definition:** state what the feature is and what problem it addresses.
2. **Mechanism:** describe the actual lifecycle, proxy, request, data, or messaging flow.
3. **Example:** give a short realistic use case and code-level detail.
4. **Trade-off:** name a limitation, failure mode, or alternative.
5. **Production check:** explain how you test, monitor, and secure it.

## Questions to practise aloud

1. What is the difference between @Valid and @Validated?
2. Where should business invariants be enforced?
3. How do you validate a collection of nested objects?
4. What is a validation group?
5. Why should exception responses avoid stack traces?
6. How do you model field-level validation errors?

## Scenario prompt

Build safe API boundaries with Jakarta Bean Validation, Spring validation, binding rules, structured error responses, and input normalization. Describe how you would apply this capability in a production service. Include architecture, failure handling, tests, observability, security, and upgrade considerations.
