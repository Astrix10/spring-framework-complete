# Spring Security — Interview Questions, Model Answers, and Explanations

Use these as spoken answers. Aim for 45–90 seconds per answer: direct definition, mechanism, example, trade-off. The model answer is a baseline; extend it with a real project example when possible.

## 1. What is the difference between 401 and 403?

**Model answer**

401 means authentication is missing or invalid; 403 means the request is understood but the authenticated principal is not authorized. Exact protocol handling may include a WWW-Authenticate challenge for 401.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 2. What is the role of SecurityFilterChain?

**Model answer**

It defines request matchers and the ordered set of security filters used for a matching request. Multiple chains can support distinct API/browser security policies.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 3. Why validate JWT audience?

**Model answer**

A signed token may be valid but intended for another service. Audience validation prevents accepting a token issued for a different resource server.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 4. CSRF versus CORS?

**Model answer**

CSRF exploits browsers automatically attaching credentials to a request; CORS controls whether browser JavaScript can read cross-origin responses. CORS is not an authorization mechanism and does not neutralize CSRF.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.

## 5. When should CSRF be disabled?

**Model answer**

Only when the application uses a request-authentication mechanism not automatically attached by the browser, such as a carefully designed stateless bearer-token API. Cookie/session browser flows generally need CSRF protection.

**Follow-up to prepare:** Explain how you would test this behavior and what could go wrong in production.


## Scenario questions

1. **Production incident:** A feature based on this chapter starts failing after deployment. What evidence would you gather first, and which execution boundary would you inspect?
2. **Scale:** Traffic increases by an order of magnitude. Which resource becomes the likely bottleneck, and how would you verify it?
3. **Correctness:** A request/message may be repeated after a timeout or crash. How do you preserve correctness?
4. **Design review:** What simpler alternative could meet the same requirement, and what would justify choosing the more complex Spring capability?

## Interview scoring rubric

- **2 points — Definition:** correct concept and responsibility.
- **2 points — Mechanism:** accurately describes lifecycle/request/data flow.
- **2 points — Example:** uses a credible code or production example.
- **2 points — Failure mode:** identifies a realistic edge case and mitigation.
- **2 points — Trade-off:** compares alternatives and explains why the chosen approach fits.

Target: 8/10 or higher, with no critical correctness gap.
