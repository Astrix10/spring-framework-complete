# Spring AI — Internal Working

## Execution model

Spring AI offers abstractions over providers, models, vector stores, tools, and chat clients. ChatClient composes prompts and invokes a model; advisors can add context or transform requests/responses. RAG quality depends on the full pipeline—document parsing, chunking, metadata, embedding model, retrieval filters, prompt construction, and evaluation—not merely the LLM. Tool calling executes application capabilities and must be authorized like any other API.

## What to inspect while debugging

- Dependency tree and the selected Spring release line.
- ApplicationContext condition report and bean definitions when startup wiring is unexpected.
- Logs, metrics, traces, and exception cause chain around the failing boundary.
- Thread, transaction, request, and security-context boundaries.
- Database queries, broker offsets/acknowledgements, and external API timeouts when relevant.

## Debugging drill

1. Reproduce the issue with the smallest focused test.
2. State the expected framework lifecycle or execution path.
3. Add targeted logging or a breakpoint at the boundary.
4. Identify whether the fault is configuration, lifecycle, data, concurrency, security, or external infrastructure.
5. Fix the root cause and add a regression test.
