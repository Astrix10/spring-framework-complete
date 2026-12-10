# Spring Security — Filter Chain, Authentication, and Authorization

## 1. Request processing
In a servlet app, `DelegatingFilterProxy` connects the servlet container to Spring Security. A request is matched to an ordered `SecurityFilterChain`; filters load context, authenticate credentials, apply exploit protections, and authorize access before MVC.

## 2. Authentication
Authentication answers: **who is making the request?** An `Authentication` represents principal, credentials, and authorities. An `AuthenticationManager` delegates to an `AuthenticationProvider`. Store passwords with a purpose-built `PasswordEncoder`; never store plaintext.

## 3. Authorization
Authorization answers: **what can this principal do?** Use request matchers for route policy and method security for business-operation policy. Enforce object ownership in server-side code; never trust a user-supplied user ID or role as proof of access.

## 4. JWT resource servers
Validate expected signature/key, issuer, temporal claims, and audience where required. Handle key rotation and clock skew. Decoding is not authorization; scopes, authorities, and object ownership still need policy checks.

## 5. CSRF and CORS differ
- **CSRF** concerns browsers automatically attaching ambient credentials (such as cookies) to forged requests.
- **CORS** is a browser-enforced cross-origin access policy; it is not authentication and does not stop non-browser clients.

Do not disable CSRF merely because the endpoint returns JSON. Decide based on credential transport and the browser threat model.

## 6. OAuth2 and OIDC
OAuth2 defines delegated authorization. OIDC adds identity semantics, including ID tokens. Access tokens are for resource access; ID tokens are for the client to learn about the authenticated user. They are not interchangeable.

## 7. Testing
Test anonymous, authenticated, insufficient-authority, owner, and admin cases. Include CSRF tests for browser/session flows. For resource servers, test issuer, audience, expiry, malformed tokens, and authority mapping.

## Official reference
- [Spring Security](https://docs.spring.io/spring-security/reference/)
- [OAuth2 Resource Server](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/index.html)
