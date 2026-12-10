# Lab — Spring AI ChatClient Quickstart

This isolated Maven application demonstrates Spring AI's `ChatClient` with the OpenAI model starter. It keeps the AI BOM separate from the base Order Service lab.

## Requirements
- JDK 21
- Maven 3.6.3+
- An API key for the configured model provider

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
curl -X POST http://localhost:8081/api/assistant -H "Content-Type: application/json" -d '{"message":"Explain dependency injection in three bullet points."}'
```

## Security and learning exercises
- Add request validation and an input-size limit.
- Add authentication and authorization before exposing the endpoint.
- Add rate limiting, model-call timeout, bounded retries, and token/cost metrics.
- Replace direct prompt pass-through with a use-case service and prompt template.
- Add a deterministic fake ChatModel for controller tests.
- Build retrieval with a vector store and tenant-aware metadata filters in Chapter 18.

**Important:** this is a minimal learning endpoint. It is not a production-ready public AI API.
