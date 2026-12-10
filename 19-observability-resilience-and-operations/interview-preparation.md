# Observability, Resilience, and Operations — Interview Preparation

## Answer structure

1. **Definition:** state what the feature is and what problem it addresses.
2. **Mechanism:** describe the actual lifecycle, proxy, request, data, or messaging flow.
3. **Example:** give a short realistic use case and code-level detail.
4. **Trade-off:** name a limitation, failure mode, or alternative.
5. **Production check:** explain how you test, monitor, and secure it.

## Questions to practise aloud

1. What is the difference between logs, metrics, and traces?
2. What makes a metric label high-cardinality?
3. How are readiness and liveness different?
4. Why must retries have limits and jitter?
5. What is an SLO and error budget?
6. What should a graceful shutdown do?

## Scenario prompt

Instrument Spring services with health, metrics, logs, traces, SLOs, and resilient failure-handling patterns. Describe how you would apply this capability in a production service. Include architecture, failure handling, tests, observability, security, and upgrade considerations.
