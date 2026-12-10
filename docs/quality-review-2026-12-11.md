# Repository Quality Review — 11 December 2026

## Review scope
Reviewed the default branch, 23 chapter folders, root documentation, both Maven applications, CI, representative chapter theory, and current official Spring compatibility documentation.

## Findings and improvements
1. Added Order Service MockMvc integration tests for creation, validation failure, and not-found behaviour.
2. Added Jakarta Validation constraints to the AI endpoint (non-blank, maximum 4,000 characters), enabled request validation, and tests that reject invalid requests before model invocation.
3. Clarified the Boot 4.2 Pulsar integration transition: Spring for Apache Pulsar remains a Spring project, while Boot's legacy Pulsar auto-configuration is deprecated in favour of `pulsar-spring`.
4. Expanded the Boot 4.2 managed-dependency matrix and added official compatibility references.
5. Added execution-level deep dives for Spring Core, Boot, MVC, JDBC transactions, JPA, Security, Cloud, and Spring AI.
6. Added a lab index, authoring checklist, security policy, and EditorConfig.
7. Kept scope transparent: chapter folders remain learning scaffolds where no dedicated runnable lab exists; question prompts are not exhaustive answer banks.

## Verification before this review
The previous GitHub Actions run passed Maven verification for both starter applications. The follow-up run must pass before these new changes are considered verified.

## Final CI evidence

- Workflow: [Maven learning labs](https://github.com/Astrix10/spring-framework-complete/actions/runs/48664720239)
- Order Service: 5 tests passed, 0 failures/errors/skips.
- Spring AI quickstart: 2 tests passed, 0 failures/errors/skips.
- Both jobs used JDK 21 and completed `mvn --batch-mode --no-transfer-progress verify` successfully.

## Remaining work
- Add dedicated runnable labs for Spring Core, AOP, MVC, WebFlux, Data JPA, Security, Cloud, Batch, Integration, Messaging, and Modulith.
- Expand question banks with detailed answer explanations.
- Add Testcontainers-backed PostgreSQL, broker, and vector-store labs where those behaviours are taught.
- Expand the enterprise project briefs into fully implemented multi-module projects.


## CI follow-up

The first post-review CI attempt exposed a Boot 4 modular test dependency change: MockMvc support is provided by `spring-boot-starter-webmvc-test`, and `AutoConfigureMockMvc` moved to `org.springframework.boot.webmvc.test.autoconfigure`. Both lab POMs and tests have been updated accordingly. The workflow actions were also moved to current major versions. Final status is determined by the latest run linked from the repository.


## Repository-wide content rebuild — 11 December 2026

The default branch now includes a learning package for all 23 chapters: expanded theory, execution/debugging notes, Mermaid diagrams, lab walkthroughs, reference exercise solutions, and model interview answers. See [the content rebuild report](content-rebuild-report-2026-12-11.md) and [curriculum index](curriculum-index.md).

A dedicated [Spring Core Lifecycle Maven lab](../labs/spring-core-lifecycle/README.md) was added. CI run [48668061110](https://github.com/Astrix10/spring-framework-complete/actions/runs/48668061110) passed all three Maven jobs using JDK 21:
- Spring Core Lifecycle: 4 tests passed.
- Order Service: 5 tests passed.
- Spring AI ChatClient: 2 tests passed.

The other chapter lab walkthroughs remain documented reference solutions until they are promoted to independent Maven projects and verified in CI. This distinction is also stated in [labs/README.md](../labs/README.md).
