# Chapter 18 — Spring AI

**Stage:** AI engineering  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Build model-connected applications with portable APIs, chat clients, prompts, embeddings, vector stores, RAG, advisors, tools, MCP, sessions, multimodal workflows, and evaluation.

## Learning objectives
- [ ] Use portable model APIs and ChatClient without tightly coupling application logic to one provider.
- [ ] Build ingestion and retrieval pipelines for grounded RAG.
- [ ] Add controlled tool calling, MCP clients/servers, structured outputs, and session memory.
- [ ] Evaluate AI quality, safety, latency, and cost using tests and observability.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Deep dive

Read the [deep dive](deep-dive.md) for RAG pipeline design, tenant isolation, prompt injection, tool authorization, and evaluation.

## Topic map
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

## Practical labs
1. Build a ChatClient endpoint using an environment-supplied provider key.
2. Create a document ingestion pipeline and a PGVector-backed RAG query.
3. Add citations and measure retrieval quality on a small evaluation set.
4. Expose a read-only internal API as a controlled @Tool.
5. Build an MCP client and a small MCP server.
6. Add session memory with retention limits and tenant isolation.
7. Add prompt-injection tests using malicious retrieved documents.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
