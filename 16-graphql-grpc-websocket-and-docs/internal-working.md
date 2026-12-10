# GraphQL, gRPC, WebSocket, and API Documentation — Internal Working and Debugging

## Execution trace

GraphQL parses and validates a query against a schema, invokes data fetchers/resolvers, and serializes a response; nested resolvers can create N+1 without batching. gRPC uses Protobuf contracts and generated clients over HTTP/2 with deadlines and status codes. WebSocket upgrades a connection and carries messages over a long-lived channel; STOMP adds routing semantics.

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

1. GraphQL resolver N+1 multiplies database calls. Batch related keys and cap query depth/complexity.
2. gRPC has no deadline and ties up resources during downstream stalls. Propagate deadlines and map status codes intentionally.
3. A WebSocket client is authorized only during handshake, but later subscribes to another user's topic. Authorize every subscription/destination and message.
4. A Protobuf field is reused with a different meaning or number. Evolve schemas compatibly and never recycle field numbers.

## Evidence to capture

- Exact JDK/build/dependency versions and active profile.
- Reproduction input, expected result, and actual result.
- Relevant framework logs and correlation/trace identifiers.
- Database query plan/transaction state, broker metadata, or thread state where relevant.
- The regression test and the CI command that validates the fix.

## Debugging drill

Take one lab from [the solution guide](examples/README.md), deliberately break a boundary, and write a short incident note containing symptom, evidence, root cause, fix, prevention, and alert/runbook change.
