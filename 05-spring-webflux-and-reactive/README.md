# Chapter 05 — Spring WebFlux and Reactive Programming

**Stage:** Web  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Learn Reactor fundamentals, non-blocking request processing, reactive data access, backpressure, WebClient, and when reactive architecture is appropriate.

## Learning objectives
- [ ] Explain Reactive Streams, Publisher, Mono, Flux, and backpressure.
- [ ] Build annotated and functional WebFlux endpoints.
- [ ] Use WebClient with timeouts, retries, and error mapping.
- [ ] Avoid blocking calls and understand the trade-offs against Spring MVC.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
- Reactive Streams contract, Publisher, Subscriber, Subscription, backpressure
- Project Reactor: Mono, Flux, operators, subscription and laziness
- Schedulers, event loops, bounded elastic, parallelism and blocking boundaries
- WebFlux annotated controllers and functional RouterFunction/HandlerFunction
- Reactive HTTP pipeline, codecs and DispatcherHandler
- WebClient request, response, filters, exchange strategies, timeout and retry
- Reactive repositories with R2DBC and reactive MongoDB
- Error handling, context propagation, cancellation, testing with StepVerifier
- MVC versus WebFlux decision criteria and mixed-stack interoperability

## Practical labs
1. Transform a synchronous downstream HTTP call into WebClient.
2. Build a Flux endpoint and verify its sequence with StepVerifier.
3. Add timeout, retry-with-backoff, and fallback behaviour.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
