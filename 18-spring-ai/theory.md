# Spring AI — Theory

## Purpose

Build model-connected applications with portable APIs, chat clients, prompts, embeddings, vector stores, RAG, advisors, tools, MCP, sessions, multimodal workflows, and evaluation.

## Core concepts
- Spring AI architecture, dependency management BOM and provider starters
- Model APIs: chat, text-to-image, transcription, text-to-speech, embeddings and streaming
- ChatClient fluent API, Prompt, system/user messages, options and response metadata
- Prompt templates, output converters and structured output to Java types
- Embeddings, similarity, metadata filters and vector-store abstraction
- Vector stores: PGVector, Redis, Elasticsearch, MongoDB, Chroma, Milvus, Qdrant and more
- Document readers, ETL ingestion, chunking, metadata, vector indexing and refresh
- RAG retrieval, QuestionAnswerAdvisor, grounding, citations and retrieval evaluation
- Advisors: composition, order, memory, safety and request/response transformation
- Session memory and conversation lifecycle; review deprecation notes in older memory APIs
- Tool calling with @Tool and function-based tools; authorization and least privilege
- MCP clients and servers, transports, tool discovery and resource access
- Agentic workflows, tool loops, human approval, bounded execution and state
- Multimodal model interactions and provider-specific capabilities
- Evaluation, guardrails, observability, tracing, token cost and latency metrics
- Prompt injection, untrusted retrieved content, data exfiltration, PII and tenant isolation
- Testing with deterministic model fakes, evaluation datasets and offline test suites

## Execution model

Spring AI offers abstractions over providers, models, vector stores, tools, and chat clients. ChatClient composes prompts and invokes a model; advisors can add context or transform requests/responses. RAG quality depends on the full pipeline—document parsing, chunking, metadata, embedding model, retrieval filters, prompt construction, and evaluation—not merely the LLM. Tool calling executes application capabilities and must be authorized like any other API.

## Design and implementation guidance

- Keep framework boundaries explicit and separate transport, application, domain, persistence, and integration responsibilities.
- Make failure behaviour visible: timeouts, retries, transaction boundaries, validation, and error contracts must be intentional.
- Keep configuration external and typed. Never store secrets in source control.
- Add tests at the boundary where behaviour matters, using real infrastructure where the infrastructure itself is under test.

## Common mistakes

- Treating an annotation as magic without understanding the container, proxy, lifecycle, or execution boundary behind it.
- Mixing dependency versions instead of using the compatible BOM or release train.
- Putting all business logic in controllers or repository interfaces.
- Assuming an in-memory test proves production database, broker, or cloud behaviour.
- Logging credentials, personal data, tokens, or untrusted prompts.

## Key takeaway

Spring AI offers abstractions over providers, models, vector stores, tools, and chat clients. ChatClient composes prompts and invokes a model; advisors can add context or transform requests/responses. RAG quality depends on the full pipeline—document parsing, chunking, metadata, embedding model, retrieval filters, prompt construction, and evaluation—not merely the LLM. Tool calling executes application capabilities and must be authorized like any other API.
