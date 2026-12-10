# Spring Security — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Role-protected Order Service

Require authentication for order APIs and separate read/admin/cancel permissions.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: configure stateless resource server, explicit request matchers, and method security. Tests cover anonymous 401, authenticated forbidden 403, permitted scope/role success.

## Lab walkthrough 2 — JWT issuer and audience validation

Configure a resource server and test accepted/rejected issuer, audience, expiry, and signature cases.

**Reference solution**

Reference solution: use issuer/JWK configuration plus an explicit audience validator. Do not accept unsigned or arbitrary algorithm tokens. Use deterministic test JWTs with controlled claims.

## Lab walkthrough 3 — CSRF browser/API comparison

Run a cookie-authenticated form endpoint and a bearer-token API and explain the different CSRF posture.

**Reference solution**

Reference solution: retain CSRF for browser-session flows; use stateless bearer flow only when browser ambient credentials are not used. Configure CORS as a separate origin policy.

## Chapter example

```java
@Configuration
@EnableMethodSecurity
class SecurityConfiguration {
    @Bean
    SecurityFilterChain api(HttpSecurity http) throws Exception {
        return http
            .csrf(csrf -> csrf.disable()) // only for a stateless bearer-token API
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.GET, "/api/catalog/**").hasAuthority("SCOPE_catalog.read")
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated())
            .oauth2ResourceServer(oauth -> oauth.jwt(Customizer.withDefaults()))
            .build();
    }
}

@Service
class OrderCancellationService {
    @PreAuthorize("hasAuthority('order.cancel')")
    public void cancel(long orderId) {
        // authorize and perform domain transition
    }
}
```

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
