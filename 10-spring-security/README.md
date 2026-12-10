# Chapter 10 — Spring Security

**Stage:** Security  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Build authentication, authorization, secure sessions, API security, OAuth2/OIDC integrations, resource servers, and method-level controls.

## Learning objectives
- [ ] Trace a request through the Security filter chain.
- [ ] Configure authentication and authorization without legacy adapter patterns.
- [ ] Secure stateless APIs with OAuth2 resource-server JWT or opaque-token validation.
- [ ] Explain OAuth2 roles, OIDC, CSRF, CORS, password storage, sessions, and method security.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Deep dive

Read the [deep dive](deep-dive.md) for Filter-chain execution, JWT validation, CSRF versus CORS, and authorization testing.

## Topic map
- SecurityFilterChain, DelegatingFilterProxy, filter ordering and SecurityContext
- Authentication, AuthenticationManager, ProviderManager, AuthenticationProvider
- UserDetailsService, PasswordEncoder, password hash migration
- AuthorizationManager, request matchers, role versus authority, method security
- SecurityContext persistence, stateless sessions, session fixation and concurrent sessions
- CSRF threats, token-based APIs, CORS, same-site cookies and browser trust boundaries
- OAuth2 Resource Server: JWT, JWK rotation, issuer/audience validation and opaque tokens
- OAuth2 Client, authorization code, PKCE, client credentials, refresh tokens
- OpenID Connect, ID tokens, UserInfo, login and logout
- Authorization Server concepts and identity provider responsibilities
- Security testing with @WithMockUser, jwt() and csrf() helpers
- Secrets, TLS, secure headers, audit events and common misconfigurations

## Practical labs
1. Secure Order Service with role-based access.
2. Configure a JWT resource server and test issuer/audience validation.
3. Demonstrate CSRF protection for browser form flows and why API choices differ.
4. Add method-level authorization for order cancellation.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
