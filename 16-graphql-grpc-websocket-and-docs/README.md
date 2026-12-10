# Chapter 16 — GraphQL, gRPC, WebSocket, and API Documentation

**Stage:** API technologies  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Extend Spring services beyond REST with GraphQL, gRPC, WebSocket messaging, SOAP integration where needed, and accurate API documentation.

## Learning objectives
- [ ] Compare REST, GraphQL, gRPC, WebSocket, and SOAP trade-offs.
- [ ] Implement GraphQL schema and resolvers with authorization and data-fetching controls.
- [ ] Understand RPC contracts, streaming, and generated code.
- [ ] Generate API documentation and design discoverable REST representations.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
- Spring for GraphQL: schema-first design, controllers, data fetchers, batching and subscriptions
- GraphQL query complexity, N+1 resolver patterns, DataLoader, authorization and error models
- Spring gRPC: service definitions, Protobuf, generated stubs, unary and streaming calls
- gRPC deadlines, metadata, status codes, interceptors and TLS
- Spring WebSocket, STOMP, message broker relay, user destinations and security
- RSocket concepts and reactive streams where appropriate
- Spring HATEOAS: links, affordances and representation models
- Spring REST Docs and generated snippets from tests
- Spring Web Services for contract-first SOAP when required

## Practical labs
1. Build a GraphQL query and mutation for orders.
2. Add DataLoader-style batching to avoid resolver N+1.
3. Define a Protobuf service contract and a unary RPC.
4. Publish STOMP notifications for order status changes.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
