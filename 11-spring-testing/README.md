# Chapter 11 — Testing Spring Applications

**Stage:** Quality engineering  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Create fast unit, slice, integration, persistence, security, reactive, contract, and container-backed tests with useful test boundaries.

## Learning objectives
- [ ] Choose the right test level for a requirement.
- [ ] Use Spring TestContext and Boot test slices effectively.
- [ ] Test MVC, WebFlux, repositories, transactions, security, messaging, and configuration.
- [ ] Use Testcontainers and contract tests to reduce environment drift.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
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

## Practical labs
1. Build an MVC slice suite for Order Controller.
2. Test JPA repository constraints with Testcontainers PostgreSQL.
3. Write a security test matrix for anonymous, user, and admin roles.
4. Create a consumer contract for the Order API.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
