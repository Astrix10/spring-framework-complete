# Spring Security — Theory

## Purpose

Build authentication, authorization, secure sessions, API security, OAuth2/OIDC integrations, resource servers, and method-level controls.

## Core concepts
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

## Execution model

The servlet security filter chain is selected for a request and runs before MVC controller invocation. Authentication filters create an Authentication, an AuthenticationProvider validates it, and the SecurityContext carries the authenticated principal. Authorization evaluates request or method access using authorities and policy managers. Filter ordering and matcher order are significant.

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

The servlet security filter chain is selected for a request and runs before MVC controller invocation. Authentication filters create an Authentication, an AuthenticationProvider validates it, and the SecurityContext carries the authenticated principal. Authorization evaluates request or method access using authorities and policy managers. Filter ordering and matcher order are significant.
