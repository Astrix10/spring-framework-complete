# Testing Spring Applications — Theory

## Purpose

Create fast unit, slice, integration, persistence, security, reactive, contract, and container-backed tests with useful test boundaries.

## Core concepts
- JUnit Jupiter, Mockito, AssertJ, test fixture and test data patterns
- Spring TestContext Framework and application-context caching
- @SpringBootTest, @WebMvcTest, @DataJpaTest, @JsonTest and custom slices
- MockMvc, WebTestClient, WebClient test support and StepVerifier
- @MockitoBean / test bean overrides, @DynamicPropertySource and profiles
- Repository tests, TestEntityManager, SQL scripts and transaction rollback
- Testcontainers for PostgreSQL, Kafka, Redis and other external dependencies
- Security tests, @WithMockUser, JWT and CSRF test helpers
- Messaging tests, asynchronous assertions and deterministic clocks
- Spring Cloud Contract, consumer-driven contract tests and WireMock
- Coverage, mutation testing, flaky tests and CI quality gates

## Execution model

The TestContext framework caches ApplicationContexts using a key derived from test configuration. Context reuse improves speed but makes mutable static test state and careless context customizers dangerous. A slice loads only a selected part of the application; integration tests should exercise real infrastructure boundaries when those boundaries are the subject of the test.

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

The TestContext framework caches ApplicationContexts using a key derived from test configuration. Context reuse improves speed but makes mutable static test state and careless context customizers dangerous. A slice loads only a selected part of the application; integration tests should exercise real infrastructure boundaries when those boundaries are the subject of the test.
