# Validation, Binding, and API Error Contracts — Theory

## Purpose

Build safe API boundaries with Jakarta Bean Validation, Spring validation, binding rules, structured error responses, and input normalization.

## Core concepts
- Jakarta Validation annotations and provider integration
- @Valid, @Validated, cascaded validation, validation groups and group sequences
- Custom ConstraintValidator and class-level constraints
- Spring DataBinder, binding errors, conversion and formatting
- Method validation and executable validation boundaries
- ProblemDetail, error codes, field violations, correlation identifiers
- Validation of nested collections, dates, money and cross-field constraints
- Input normalization, allowlists, size limits and safe error messages

## Execution model

Validation is usually triggered at framework boundaries: MVC request-body binding, method validation interceptors, or explicit Validator calls. Constraint validation is distinct from domain invariants. A valid DTO does not guarantee a business operation is valid under current database state or concurrent updates.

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

Validation is usually triggered at framework boundaries: MVC request-body binding, method validation interceptors, or explicit Validator calls. Constraint validation is distinct from domain invariants. A valid DTO does not guarantee a business operation is valid under current database state or concurrent updates.
