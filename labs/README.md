# Runnable Maven Labs

This index lists only applications with a Maven build that can be executed and verified. Chapter folders also contain guided exercises and reference solutions; those are learning material and should not be confused with runnable modules.

| Lab | Concepts | Verification |
|---|---|---|
| [Spring Core Lifecycle](spring-core-lifecycle/README.md) | IoC, constructor injection, qualifiers, singleton/prototype scopes, ObjectProvider, application events | `cd labs/spring-core-lifecycle && mvn --batch-mode verify` |
| [Order Service](order-service/README.md) | Boot, MVC, validation, Data JPA, H2, transactions, Problem Details | `cd labs/order-service && mvn --batch-mode verify` |
| [Spring AI ChatClient](spring-ai-quickstart/README.md) | ChatClient, request validation, provider configuration | `cd labs/spring-ai-quickstart && mvn --batch-mode verify` |

## Requirements
- JDK 21
- Maven 3.6.3 or later
- A provider key only when running the AI app against the real provider; CI tests do not call a live model.

## Run tests
```bash
cd labs/spring-core-lifecycle && mvn --batch-mode verify
cd ../order-service && mvn --batch-mode verify
cd ../spring-ai-quickstart && mvn --batch-mode verify
```

GitHub Actions runs all three Maven verification jobs.

## Scope and limitations
- Spring Core Lifecycle is a focused container lab. It demonstrates in-process application events; these events are not durable broker messages.
- Order Service uses an in-memory H2 database and has no authentication in its first teaching iteration.
- The AI quickstart needs authentication, authorization, rate limits, quotas, and monitoring before public use.
- Other chapter labs are documented in each chapter's `examples/README.md` and `exercises/solutions.md`; they are not currently standalone Maven modules.
