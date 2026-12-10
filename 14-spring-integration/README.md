# Chapter 14 — Spring Integration and Enterprise Integration Patterns

**Stage:** Integration and messaging  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Connect heterogeneous systems using channels, endpoints, routers, filters, transformers, gateways, adapters, and enterprise integration patterns.

## Learning objectives
- [ ] Model message-driven workflows using Spring Integration abstractions.
- [ ] Choose channels and endpoints for an integration topology.
- [ ] Implement routing, filtering, transformation, enrichment, and error handling.
- [ ] Design reliable file, HTTP, JDBC, and messaging adapters.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
- Message, MessageChannel, MessageHeaders, MessageBuilder
- Direct, PublishSubscribe, Queue, Executor, Priority and Rendezvous channels
- Service Activator, Transformer, Filter, Router, Splitter, Aggregator, Resequencer
- Messaging Gateway and request/reply patterns
- ErrorChannel, error flow, retry advice and idempotent receiver
- File, FTP/SFTP, HTTP, JDBC, JMS, AMQP and Kafka adapters
- Pollers, scheduling, transactions, concurrency and ordering
- Enterprise Integration Patterns and flow observability

## Practical labs
1. Build an inbound file integration flow with validation and routing.
2. Create a message transformer and aggregator for a split workflow.
3. Route failures to an error flow and dead-letter destination.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
