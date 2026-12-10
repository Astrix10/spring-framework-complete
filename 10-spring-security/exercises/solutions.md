# Spring Security — Lab and Exercise Reference Solutions

> These are solution guides for the chapter's stated exercises. They provide implementation decisions, code-level direction, verification scenarios, and expected behavior. A guide is not automatically a separately runnable Maven module; only projects listed in the root [runnable lab index](../../labs/README.md) are currently built by CI.

## Solution 1 — Role-protected Order Service

**Problem:** Require authentication for order APIs and separate read/admin/cancel permissions.

**Reference approach:** Reference solution: configure stateless resource server, explicit request matchers, and method security. Tests cover anonymous 401, authenticated forbidden 403, permitted scope/role success.

**Verification checklist**
- [ ] Happy path produces the expected result.
- [ ] Invalid or missing input is rejected at the correct boundary.
- [ ] A failure does not leave partial state or an unbounded resource.
- [ ] A focused automated test proves the behavior.

## Solution 2 — JWT issuer and audience validation

**Problem:** Configure a resource server and test accepted/rejected issuer, audience, expiry, and signature cases.

**Reference approach:** Reference solution: use issuer/JWK configuration plus an explicit audience validator. Do not accept unsigned or arbitrary algorithm tokens. Use deterministic test JWTs with controlled claims.

**Verification checklist**
- [ ] Test both the normal and exceptional path.
- [ ] Test boundary values and repeated invocation.
- [ ] Verify observable output/state, not only mocked method calls.

## Solution 3 — CSRF browser/API comparison

**Problem:** Run a cookie-authenticated form endpoint and a bearer-token API and explain the different CSRF posture.

**Reference approach:** Reference solution: retain CSRF for browser-session flows; use stateless bearer flow only when browser ambient credentials are not used. Configure CORS as a separate origin policy.

**Verification checklist**
- [ ] Test restart/retry/concurrency/security behavior where relevant.
- [ ] Document assumptions and operational limits.
- [ ] Add a regression test for the failure mode.

## Worked reference implementation excerpt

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

Use the snippet as the center of the solution, not as a substitute for the surrounding application wiring. Keep controllers/adapters thin, put business decisions in an application/domain service, and isolate external dependencies behind explicit interfaces.

## Definition of done

A lab is complete when the code compiles, tests pass on the declared JDK/version line, run instructions work from a clean checkout, expected output is documented, and the solution explains at least one alternative and one failure mode. Do not mark a prose-only walkthrough as a runnable lab.
