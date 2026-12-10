# Spring AI — Internal Working and Debugging

## Execution trace

A request enters the application and is converted into a Prompt with system/user messages and options. ChatClient selects a model provider and receives a response or tool-call request. A tool execution loop validates tool schema, checks caller authorization/policy, executes an allowlisted function, and returns a result to the model. RAG retrieves tenant-filtered chunks, builds context, generates an answer, and attaches evidence/citations.

## What to inspect

1. **Configuration:** resolved properties, selected profile, dependency versions, and auto-configuration/registration conditions.
2. **Object or request boundary:** which Spring component receives the call first, and which adapter/resolver/interceptor runs next.
3. **Resource ownership:** who opens/closes the connection, subscription, context, thread, or stream?
4. **Failure mapping:** where are exceptions translated, retried, rolled back, acknowledged, or returned?
5. **Evidence:** logs, metrics, traces, query counts, thread dumps, broker offsets, or test output.

## Debugging playbook

1. Reproduce the issue with the smallest test or request.
2. State the expected lifecycle/contract as a sequence of steps.
3. Add a breakpoint or telemetry at the boundary—not everywhere.
4. Compare expected and actual execution order.
5. Check the relevant Spring proxy/context/resource boundary.
6. Fix the underlying design/configuration and add a regression test.

## Chapter-specific failure catalogue

1. Prompt injection is present in retrieved documents. Mark retrieved text as untrusted, isolate instructions, constrain tools, and test adversarial documents.
2. A vector query retrieves another tenant's chunk. Enforce tenant and ACL metadata filters before retrieval results enter the prompt; add isolation tests.
3. A model hallucinates a citation. Generate citations from retrieved chunk IDs and verify evidence mapping server-side.
4. An agent loops or repeats a side effect. Bound iterations/time/cost, deduplicate tool calls, and require human approval for high-impact actions.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
