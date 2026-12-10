# Performance, Security, and Production Design — Interview Preparation

## Answer structure

1. **Definition:** state what the feature is and what problem it addresses.
2. **Mechanism:** describe the actual lifecycle, proxy, request, data, or messaging flow.
3. **Example:** give a short realistic use case and code-level detail.
4. **Trade-off:** name a limitation, failure mode, or alternative.
5. **Production check:** explain how you test, monitor, and secure it.

## Questions to practise aloud

1. Why can increasing thread count reduce throughput?
2. How do you size a connection pool across replicas?
3. What is cache stampede?
4. Why is p95/p99 more useful than average latency?
5. How do you approach a production memory leak?
6. What belongs in a production readiness review?

## Scenario prompt

Tune real Spring workloads using measurement, query plans, cache strategy, pool sizing, safe concurrency, secure defaults, and production readiness reviews. Describe how you would apply this capability in a production service. Include architecture, failure handling, tests, observability, security, and upgrade considerations.
