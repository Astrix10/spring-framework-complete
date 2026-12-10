# GraphQL, gRPC, WebSocket, and API Documentation — Theory

## Purpose

Extend Spring services beyond REST with GraphQL, gRPC, WebSocket messaging, SOAP integration where needed, and accurate API documentation.

## Core concepts
- Spring for GraphQL: schema-first design, controllers, data fetchers, batching and subscriptions
- GraphQL query complexity, N+1 resolver patterns, DataLoader, authorization and error models
- Spring gRPC: service definitions, Protobuf, generated stubs, unary and streaming calls
- gRPC deadlines, metadata, status codes, interceptors and TLS
- Spring WebSocket, STOMP, message broker relay, user destinations and security
- RSocket concepts and reactive streams where appropriate
- Spring HATEOAS: links, affordances and representation models
- Spring REST Docs and generated snippets from tests
- Spring Web Services for contract-first SOAP when required

## Execution model

GraphQL resolves a selection set field-by-field, so resolver invocation count and batching matter. gRPC uses Protobuf contracts and HTTP/2 transport, with deadlines and status codes that should be propagated deliberately. WebSocket is a long-lived bidirectional connection and needs explicit authentication, authorization, and lifecycle handling.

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

GraphQL resolves a selection set field-by-field, so resolver invocation count and batching matter. gRPC uses Protobuf contracts and HTTP/2 transport, with deadlines and status codes that should be propagated deliberately. WebSocket is a long-lived bidirectional connection and needs explicit authentication, authorization, and lifecycle handling.
