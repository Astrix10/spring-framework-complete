# Spring AI — Chat, RAG, Tools, and Safety

## 1. ChatClient is orchestration, not a quality guarantee
`ChatClient` composes prompts, model options, advisors, and response handling. A provider abstraction reduces coupling but does not make every provider feature identical. Record provider, model, options, token limits, and failure policy.

## 2. RAG is a data pipeline
1. Authorize source discovery.
2. Parse documents and preserve source metadata.
3. Chunk based on structure and token constraints.
4. Generate embeddings with a recorded model/version.
5. Index with tenant and ACL metadata.
6. Apply query-time authorization filters before retrieval.
7. Retrieve and optionally rerank.
8. Build prompts that separate trusted instructions from untrusted content.
9. Generate with source references.
10. Evaluate retrieval relevance, groundedness, usefulness, latency, and cost.

A vector similarity score is not proof that content is relevant or authorized.

## 3. Tenant isolation
Apply tenant and document-access filters in retrieval, not only in prompt text. Revalidate permissions when access changes. Never allow a query parameter or prompt to select another tenant.

## 4. Prompt injection
Retrieved documents, web pages, user prompts, tool results, and model output are data—not trusted application instructions. Prompt wording is not the security boundary. Enforce access in code and tool handlers.

## 5. Tool calling and MCP
A model may request a tool call; the application decides whether it is allowed. Validate arguments, bind identity/tenant from the authenticated context, enforce least privilege, timeouts, rate limits, and audit side effects. Require human approval for consequential actions where appropriate.

MCP standardizes discovery and invocation of tools/resources; it does not automatically make tools safe or authorized.

## 6. Memory and retention
Conversation memory is application data. Define retention, deletion, access, tenant isolation, and sensitive-data policies. Do not assume provider conversation state is equivalent to a secure application data store.

## 7. Evaluation
Maintain a fixed evaluation set with expected source documents and representative failures. Measure retrieval quality, groundedness, refusal correctness, citation quality, latency, and cost. Use deterministic test doubles for unit tests and offline evaluations; keep CI free of live provider calls.

## Official reference
- [Spring AI](https://docs.spring.io/spring-ai/reference/)
- [Spring AI project setup](https://docs.spring.io/spring-ai/reference/getting-started.html)
- [Spring AI OpenAI Chat](https://docs.spring.io/spring-ai/reference/api/chat/openai-chat.html)
