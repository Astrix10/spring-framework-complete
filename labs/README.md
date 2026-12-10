# Runnable Maven Labs

These are the repository's executable starter applications. They are deliberately small and are not production-hardened reference systems.

| Lab | Main concepts | Start |
|---|---|---|
| [Order Service](order-service/README.md) | Boot, MVC, Validation, Data JPA, H2, transactions, Problem Details | `cd labs/order-service && mvn verify` |
| [Spring AI ChatClient](spring-ai-quickstart/README.md) | Boot, Spring AI BOM, ChatClient, environment credentials, request validation | `cd labs/spring-ai-quickstart && mvn verify` |

## Requirements
- JDK 21
- Maven 3.6.3 or later
- An OpenAI API key only when running the AI app against the real provider. CI tests do not use a live model.

## Verify
```bash
cd labs/order-service && mvn --batch-mode verify
cd ../spring-ai-quickstart && mvn --batch-mode verify
```

GitHub Actions runs both Maven verification commands as a matrix.

## Scope
- Order Service uses an in-memory H2 database and has no authentication in this first lab.
- The AI app must gain authentication, authorization, rate limits, quotas, and monitoring before public use.
- Chapter lab descriptions that are not listed here are implementation exercises, not executable Maven projects yet.
