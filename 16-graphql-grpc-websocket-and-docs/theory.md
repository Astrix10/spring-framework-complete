# GraphQL, gRPC, WebSocket, and API Documentation — Complete Theory Guide

> **Learning intent:** Select API interaction patterns based on consumer needs, transport guarantees, schema evolution, authorization, and operational constraints.
>
> This guide is written as a teaching document. Read it in sequence, trace the diagram, run the examples, then attempt the labs before opening the solutions.

## 1. Why this capability exists

REST, GraphQL, gRPC, WebSocket, and SOAP solve different interaction problems. They are not simply interchangeable syntax choices. The contract must express data ownership, compatibility, authentication, deadlines, error semantics, and client expectations.

The important distinction is between an API and its runtime semantics. An annotation, interface, or starter only contributes metadata or an abstraction. The framework still has to resolve configuration, choose implementations, cross execution boundaries, manage resources, and translate failures. To understand the technology deeply, ask three questions for every feature: **who owns the behavior, when does it execute, and what boundary can make it fail?**

## 2. Core concepts

- **GraphQL:** Schema defines query/mutation/subscription types; resolvers fetch data. Control query depth/complexity, pagination, authorization, and batching.
- **gRPC and Protobuf:** IDL-first contract generates stubs. Unary and streaming calls use status codes, metadata, deadlines, and TLS. Schema evolution must preserve wire compatibility.
- **WebSocket/STOMP:** Long-lived connections require authentication, origin policy, message authorization, heartbeat, reconnect, backpressure, and horizontal fan-out strategy.
- **HATEOAS and REST Docs:** HATEOAS embeds navigable links/affordances where discoverability matters. REST Docs derives documentation snippets from tested interactions.
- **SOAP and RSocket:** Use SOAP for established contract/interoperability requirements; use RSocket only where its interaction model and ecosystem are justified.

## 3. Runtime / execution model

GraphQL parses and validates a query against a schema, invokes data fetchers/resolvers, and serializes a response; nested resolvers can create N+1 without batching. gRPC uses Protobuf contracts and generated clients over HTTP/2 with deadlines and status codes. WebSocket upgrades a connection and carries messages over a long-lived channel; STOMP adds routing semantics.

The diagram in [the chapter flow diagrams](diagrams/README.md) gives the lifecycle at a glance. Use it to explain the execution order without relying on annotation names alone.

## 4. Worked example

The following example demonstrates the central pattern for this chapter. It is a focused teaching excerpt; supporting configuration, imports, domain types, and test fixtures are described in [the lab solution guide](examples/README.md) and [exercise solutions](exercises/solutions.md).

```java
type Query {
  order(id: ID!): Order
}

type Order {
  id: ID!
  status: String!
  lines: [OrderLine!]!
}

@Controller
class OrderGraphqlController {
    private final OrderQueryService queries;

    OrderGraphqlController(OrderQueryService queries) {
        this.queries = queries;
    }

    @QueryMapping
    OrderView order(@Argument String id) {
        return queries.findOrder(id);
    }
}

// Example Protobuf contract:
// service Inventory { rpc Reserve(ReserveRequest) returns (ReserveReply); }
```

When reading the example, identify:
1. The entry point and the object/contract being invoked.
2. The Spring-managed boundary (if any).
3. The framework abstraction that owns resource or execution management.
4. The failure that must be translated, retried, rolled back, rejected, or observed.
5. The test that would prove the observable behavior.

## 5. Design choices and trade-offs

Use REST for broad interoperability and resource semantics; GraphQL when clients need flexible related data and schema governance is mature; gRPC for typed internal RPC/streaming with deadlines; WebSocket for server-pushed or bidirectional sessions. Put authorization at resolver/service/message boundaries, not only at connection establishment.

A good design is not the one with the most Spring annotations. It is the simplest design that meets the workload and correctness requirements while making failure behavior explicit.

## 6. Failure modes to recognize

- GraphQL resolver N+1 multiplies database calls. Batch related keys and cap query depth/complexity.
- gRPC has no deadline and ties up resources during downstream stalls. Propagate deadlines and map status codes intentionally.
- A WebSocket client is authorized only during handshake, but later subscribes to another user's topic. Authorize every subscription/destination and message.
- A Protobuf field is reused with a different meaning or number. Evolve schemas compatibly and never recycle field numbers.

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
