# Lab — Spring AI ChatClient Quickstart

This isolated Maven application demonstrates Spring AI's `ChatClient` with the OpenAI model starter. It keeps the AI BOM separate from the base Order Service lab.

## Requirements
- JDK 21
- Maven 3.6.3 or later
- An API key for the configured model provider when running against the real provider

## Configure credentials

PowerShell:
```powershell
$env:OPENAI_API_KEY = "your-key-in-your-shell"
```

macOS/Linux:
```bash
export OPENAI_API_KEY="your-key-in-your-shell"
```

Never put an API key in `application.yml`, source files, screenshots, or Git history.

## Run
```bash
mvn spring-boot:run
```

Call the endpoint with a prompt:
```bash
curl -X POST http://localhost:8081/api/assistant \
  -H "Content-Type: application/json" \
  -d '{"message":"Explain dependency injection in three bullet points."}'
```

The endpoint rejects blank prompts and prompts longer than 4,000 characters. This is a character limit, not a model-token limit.

## Verify without provider credentials
```bash
mvn --batch-mode verify
```

Validation tests use a mocked ChatClient and do not make live model calls or require an API key.

## Security and learning exercises
- Add authentication and authorization before exposing the endpoint.
- Add rate limiting, model-call timeouts, bounded retry budgets, provider quotas, and token/cost metrics.
- Replace direct prompt pass-through with a use-case service and versioned prompt template.
- Add deterministic tests for successful responses and provider failures.
- Build retrieval with a vector store and tenant-aware metadata filters in Chapter 18.

**Important:** this is a minimal learning endpoint. It is not a production-ready public AI API.
