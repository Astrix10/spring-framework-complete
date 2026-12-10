# Spring Security — Complete Theory Guide

> **Learning intent:** Trace authentication and authorization through the filter chain and secure browser/API boundaries with correct protocol semantics.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

Authentication establishes who or what the caller is; authorization decides what that principal may do. A valid JWT is not automatically authorized for every API. Security is a sequence of filters and decisions before application logic, plus method-level enforcement at sensitive service boundaries.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **Filter chain and context:** SecurityFilterChain defines ordered filters and matchers. SecurityContext holds Authentication for the current execution; persistence differs between session and stateless modes.
- **Authentication providers:** AuthenticationManager delegates to one or more providers. UserDetailsService loads user data; PasswordEncoder verifies salted password hashes.
- **JWT resource server:** Validate signature using trusted keys, issuer, audience, time claims, and allowed algorithms. Map claims/scopes to authorities deliberately.
- **CSRF and CORS:** CSRF concerns ambient browser credentials such as cookies; CORS is a browser cross-origin access policy. CORS is not authentication and does not replace CSRF protection.
- **OAuth2 and OIDC:** OAuth2 is delegated authorization; OIDC adds an identity layer. Access tokens and ID tokens have different intended audiences and should not be confused.

## 3. Runtime / execution model

The servlet container delegates through DelegatingFilterProxy into FilterChainProxy. SecurityFilterChain selection determines the filters for a request. Authentication filters extract credentials and delegate to AuthenticationManager/ProviderManager; successful authentication populates SecurityContext. Authorization filters evaluate request matchers/authorities before the controller. Method security can apply additional checks at service methods.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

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

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Disable CSRF only when the API is genuinely stateless and credentials are not automatically attached by the browser. Keep CSRF protection for cookie/session browser flows. Validate JWT issuer and audience, use trusted JWK sources, rotate keys, and authorize at both endpoint and sensitive service boundaries.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- A token signature is valid but the token was issued for another audience. Validate issuer and audience, not only signature and expiry.
- A route matcher is too broad and shadows a more specific rule. Order matchers deliberately and test anonymous/user/admin cases.
- CORS is disabled/enabled as a substitute for CSRF. Treat them as different browser security controls.
- A method-level expression is bypassed due to proxy self-invocation. Keep protected operations on externally invoked Spring beans and test the service boundary.

## 7. Testing strategy

Test at the boundary where the claim is made. Use a unit test for deterministic business rules; a Spring slice for framework binding/configuration; a full application test for wiring; and real infrastructure (typically Testcontainers or an equivalent controlled environment) when database, broker, or protocol semantics are part of the requirement. Include negative cases and failure paths, not only the happy path.

## 8. Production checklist

- [ ] Configuration is typed, validated, and externalized; secrets are not committed.
- [ ] Timeouts, retries, resource limits, and failure semantics are explicit where relevant.
- [ ] Logs/metrics/traces expose useful behavior without leaking payloads or credentials.
- [ ] Tests cover success, invalid input, missing resources, concurrency/failure, and boundary conditions.
- [ ] Dependency versions follow the repository's [version matrix](../VERSION-MATRIX.md) and official release-train compatibility.
- [ ] The design explains its consistency, idempotency, and recovery guarantees.

## 9. Self-check

Without looking at the code, explain the mental model, draw the execution path, identify two failure modes, and justify one alternative design. Then answer the questions in [answers and explanations](questions/answers-and-explanations.md).
