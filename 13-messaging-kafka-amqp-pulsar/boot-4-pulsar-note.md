# Pulsar Integration Note for the Boot 4.2 Baseline

Spring for Apache Pulsar remains listed as a Spring project, but the Boot integration needs special care in this repository's Boot 4.2 baseline.

Spring Boot 4.2 deprecates its legacy Pulsar auto-configuration classes and properties in favour of the newer `pulsar-spring` integration. Do not copy older `spring.pulsar.*` Boot examples into a new Boot 4.2 application without checking the current migration path.

For this curriculum:
- Learn Pulsar topics, subscriptions, schemas, acknowledgement, and redelivery semantics separately from Boot auto-configuration.
- Use current Spring for Apache Pulsar documentation for the integration version selected by the lab.
- Keep broker, client, integration, and Boot versions explicit.
- Add a broker-backed integration test before calling a Pulsar lab verified.
- Do not infer that an official project means its old Boot starter remains the recommended integration for every Boot release.

References:
- [Spring for Apache Pulsar](https://spring.io/projects/spring-pulsar)
- [Spring Boot deprecated API list](https://docs.spring.io/spring-boot/api/java/deprecated-list.html)
