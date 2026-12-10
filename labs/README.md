# Runnable Maven Labs

This index lists only applications with a Maven build that can be executed and verified. Chapter folders also contain guided exercises and reference solutions; those are learning material and should not be confused with runnable modules.

| Lab | Concepts | Verification |
|---|---|---|
| [Order Service](order-service/README.md) | Boot, MVC, validation, Data JPA, H2, transactions, Problem Details | `cd labs/order-service && mvn --batch-mode verify` |
| [Spring AI ChatClient](spring-ai-quickstart/README.md) | ChatClient, request validation, provider configuration | `cd labs/spring-ai-quickstart && mvn --batch-mode verify` |

## Requirements
- JDK 21
- Maven 3.6.3 or later
- Provider key only when running the AI app against the real provider; CI tests do not call a live model.

## Run tests
```bash
cd labs/order-service && mvn --batch-mode verify
cd ../spring-ai-quickstart && mvn --batch-mode verify
```

GitHub Actions runs these two Maven verification jobs.

## Scope and limitations
- Order Service uses an in-memory H2 database and has no authentication in its first teaching iteration.
- The AI quickstart needs authentication, authorization, rate limits, quotas, and monitoring before public deployment.
- Other chapter labs are documented in each chapter's `examples/README.md` and `exercises/solutions.md`; they are not currently standalone Maven modules.
