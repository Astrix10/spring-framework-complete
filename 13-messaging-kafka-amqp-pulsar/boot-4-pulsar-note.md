# Pulsar Integration Note for the Boot 4.2 Baseline

## Project ownership and maintenance status

On 10 November 2026, Spring announced that Spring for Apache Pulsar is moving to a new official home as a subproject of Apache Pulsar at the Apache Software Foundation. The new project name is **Apache Pulsar support for Spring**.

Important consequences:

- Spring for Apache Pulsar **2.0.8 is the final release under the Spring project umbrella**.
- Spring will no longer publish maintenance patches, bug fixes, or new releases for the old integration.
- The existing Spring Boot starter version 2.0.8 remains available with Spring Boot 4.2.0.
- Future starter releases, maintenance, and features move to the Apache Pulsar project. New applications should adopt the new project's dependency coordinates and packages.
- The Spring Cloud Stream Pulsar binder is also transitioning to the Apache Pulsar support project; Spring Cloud Stream includes a 5.1.0 binder release during the transition.

## Guidance for this curriculum

- Learn Pulsar topics, subscriptions, schemas, acknowledgement, redelivery, and ordering independently from Boot auto-configuration.
- Use 2.0.8 only when specifically reproducing the last Spring-maintained integration with Boot 4.2.0.
- For new projects, use the maintained Apache Pulsar support for Spring documentation and starter rather than copying legacy `spring.pulsar.*` Boot properties.
- Keep broker, client, integration, and Boot versions explicit.
- Add a broker-backed integration test before calling a Pulsar lab verified.
- Do not infer ongoing support from the availability of an old artifact in Maven Central.

## Official sources

- [Spring announcement: New Home for Spring for Apache Pulsar — 10 November 2026](https://spring.io/blog/2026/11/10/spring-pulsar-new-home-asf/)
- [Spring for Apache Pulsar project page](https://spring.io/projects/spring-pulsar)
- [Spring Boot 4.2.0 announcement](https://spring.io/blog/2026/11/19/spring-boot-4-2-0-available-now/)
