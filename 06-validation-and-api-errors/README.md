# Chapter 06 — Validation, Binding, and API Error Contracts

**Stage:** Web foundations  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Build safe API boundaries with Jakarta Bean Validation, Spring validation, binding rules, structured error responses, and input normalization.

## Learning objectives
- [ ] Separate transport DTO validation from domain invariants.
- [ ] Use built-in and custom constraints, groups, and method validation appropriately.
- [ ] Return consistent errors without leaking implementation details.
- [ ] Test invalid, boundary, and adversarial input.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
- Jakarta Validation annotations and provider integration
- @Valid, @Validated, cascaded validation, validation groups and group sequences
- Custom ConstraintValidator and class-level constraints
- Spring DataBinder, binding errors, conversion and formatting
- Method validation and executable validation boundaries
- ProblemDetail, error codes, field violations, correlation identifiers
- Validation of nested collections, dates, money and cross-field constraints
- Input normalization, allowlists, size limits and safe error messages

## Practical labs
1. Add nested DTO validation to Order Service.
2. Write a class-level date-range validator.
3. Build a standardized validation ProblemDetail response.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
