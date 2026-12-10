# Spring AI — Examples, Lab Walkthroughs, and Expected Results

## Scope and execution status

This chapter contains a worked solution guide and focused code example. Unless a Maven project for this chapter is listed in the root [runnable lab index](../../labs/README.md), these exercises are **documented reference walkthroughs**, not CI-verified standalone applications. Do not mistake a suggested code excerpt for a complete build.

## Environment

Use the JDK and Spring release line recorded in [VERSION-MATRIX.md](../../VERSION-MATRIX.md). For a Boot-based lab, generate the project from the matching Spring Initializr release and keep the Boot BOM in control of managed dependency versions. Never commit credentials.

## Lab walkthrough 1 — Validated ChatClient endpoint

Build a request/response API with request-size validation and deterministic service tests.

**Implementation plan**

1. Create the smallest application boundary and define the input/output contract.
2. Implement the central behavior using the reference approach below.
3. Add explicit error handling and configuration.
4. Add a focused test for success and invalid/failure behavior.

**Reference solution**

Reference solution: isolate ChatClient creation in configuration, validate non-blank and max length, map provider errors safely, and mock/fake model output for tests. Never commit provider keys.

## Lab walkthrough 2 — Tenant-aware RAG

Ingest documents with tenant/ACL metadata, retrieve only authorized chunks, and answer with citations.

**Reference solution**

Reference solution: enforce authorization in the retrieval query, include chunk ID/source/version in context, construct citations from those IDs, and test cross-tenant retrieval denial.

## Lab walkthrough 3 — Controlled tool calling

Expose a read-only order-status tool and prove callers cannot access other users' orders.

**Reference solution**

Reference solution: tool input uses typed schema; tool implementation re-checks principal authorization and tenant; tool calls are rate-limited/audited. Model instruction is not an authorization boundary.

## Chapter example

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

## Expected evidence

- Build/test output from a clean checkout.
- Tests that assert observable behavior and failure paths.
- A short README recording setup, commands, expected output, and teardown.
- A short design note describing trade-offs and production caveats.

## Full runnable applications

The current CI matrix verifies the dedicated projects in [labs/README.md](../../labs/README.md). Chapter walkthroughs should be promoted to standalone Maven modules one at a time after dependencies, configuration, tests, and local run instructions are complete.
