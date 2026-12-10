# Spring AI — Complete Theory Guide

> **Learning intent:** Build model-connected systems with controlled prompts, ingestion/retrieval, tools, memory, evaluation, and security boundaries.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

An LLM call is an unreliable external dependency whose output is probabilistic and untrusted. A RAG system is not merely a vector database query: it is an ingestion, retrieval, authorization, grounding, generation, and evaluation pipeline. Tool calls are privileged application actions and must be authorized independently of model output.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **ChatClient and model portability:** Use the fluent API and provider-specific options behind an application boundary. Keep provider credentials and model settings external.
- **Embeddings and vector stores:** An embedding model maps text to vectors; a vector store indexes vectors plus metadata. Similarity is a retrieval signal, not proof of truth or authorization.
- **RAG ingestion:** Parse documents, normalize, chunk, attach provenance/tenant/security metadata, embed, index, and reprocess when source content changes.
- **Retrieval and grounding:** Apply tenant/access filters before content reaches the model, retrieve with appropriate similarity/hybrid search, rerank if necessary, and require citations to source chunks.
- **Tools, MCP, and memory:** Allowlist tools, validate input, enforce least privilege and approval for sensitive actions. Bound agent loops and memory retention; treat tool results and retrieved data as untrusted.

## 3. Runtime / execution model

A request enters the application and is converted into a Prompt with system/user messages and options. ChatClient selects a model provider and receives a response or tool-call request. A tool execution loop validates tool schema, checks caller authorization/policy, executes an allowlisted function, and returns a result to the model. RAG retrieves tenant-filtered chunks, builds context, generates an answer, and attaches evidence/citations.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
@RestController
@RequestMapping("/api/assistant")
class AssistantController {
    private final ChatClient chatClient;

    AssistantController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @PostMapping
    AssistantResponse ask(@Valid @RequestBody AssistantRequest request) {
        String answer = chatClient.prompt()
            .system("Answer only from supplied evidence. State when evidence is insufficient.")
            .user(request.question())
            .call()
            .content();
        return new AssistantResponse(answer);
    }
}

record AssistantRequest(@NotBlank @Size(max = 4000) String question) {}
record AssistantResponse(String answer) {}
```

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Start with a deterministic chat or retrieval use case before introducing agents. Choose chunking/retrieval based on an evaluation set; do not guess from one successful demo. Enforce tenant/document ACL filtering in retrieval, not in the prompt. Use approval and idempotency for side-effecting tools.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- Prompt injection is present in retrieved documents. Mark retrieved text as untrusted, isolate instructions, constrain tools, and test adversarial documents.
- A vector query retrieves another tenant's chunk. Enforce tenant and ACL metadata filters before retrieval results enter the prompt; add isolation tests.
- A model hallucinates a citation. Generate citations from retrieved chunk IDs and verify evidence mapping server-side.
- An agent loops or repeats a side effect. Bound iterations/time/cost, deduplicate tool calls, and require human approval for high-impact actions.

## 7. Testing strategy

Test at the boundary where the claim is made. Use a unit test for deterministic business rules; a Spring slice for framework binding/configuration; a full application test for wiring; and real infrastructure (typically Testcontainers or an equivalent controlled environment) when database, broker, or protocol semantics are part of the requirement. Include negative cases and failure paths, not only the happy path.

## 8. Production checklist

- [ ] Configuration is typed, validated, and externalized; secrets are not committed.
- [ ] Timeouts, retries, resource limits, and failure semantics are explicit where relevant.
- [ ] Logs/metrics/traces expose useful behavior without leaking payloads or credentials.
- [ ] Tests cover success, invalid input, missing resources, concurrency/failure, and boundary conditions.
- [ ] Dependency versions follow the repository's [version matrix](../VERSION-MATRIX.md) and official release-train compatibility.
- [ ] The design explains its consistency, idempotency, and recovery guarantees.

## 9. Self-check

Without looking at the code, explain the mental model, draw the execution path, identify two failure modes, and justify one alternative design. Then answer the questions in [answers and explanations](questions/answers-and-explanations.md).
