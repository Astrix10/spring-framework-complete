# Version Matrix and Compatibility Policy

**Checked on:** 11 December 2026. Release versions move; re-check official release pages before upgrading or starting a long-lived production project.

## Learning baseline

| Component | Baseline | Compatibility note |
|---|---:|---|
| Java | 21 | Recommended learning JDK. |
| Spring Boot | 4.2.0 | Requires Java 17+ and Spring Framework 7.1.0+. |
| Spring Framework | 7.1.0 | Selected by Boot 4.2.0 dependency management. |
| Spring Cloud | 2026.0.0 | Official train reference lists Boot 4.2.0 as supported. |
| Spring AI | 2.1.0 | Spring AI 2.1.x requires Java 17+ and Boot 4.2.x. |
| Spring Data | 2026.1.0 | Managed by Spring Boot 4.2.0. |
| Spring Security | 7.2.0 | Managed by Spring Boot 4.2.0. |
| Spring Batch | 6.1.0 | Managed by Spring Boot 4.2.0. |
| Spring Integration | 7.2.0 | Managed by Spring Boot 4.2.0. |
| Spring Kafka | 4.2.0 | Managed by Spring Boot 4.2.0. |
| Spring GraphQL | 2.1.0 | Managed by Spring Boot 4.2.0. |
| Spring HATEOAS | 3.2.0 | Managed by Spring Boot 4.2.0. |
| Spring REST Docs | 4.1.0 | Managed by Spring Boot 4.2.0. |

The exact managed versions above are the baseline used when this repository was reviewed. Check the Boot release notes and dependency tree if the parent POM or BOM changes.

## Important Boot 4.2 migration notes

- Boot 4.2 deprecates legacy `RestTemplate` and `TestRestTemplate` support in favour of `RestClient` and `RestTestClient`; prefer the newer clients for new code.
- **Pulsar has moved out of the Spring project umbrella.** Spring announced on 10 November 2026 that Spring for Apache Pulsar 2.0.8 is its final Spring release; Spring will no longer maintain the old integration. The old Boot starter remains available for Boot 4.2.0, but new maintenance and releases move to the Apache Pulsar project’s new Spring support subproject. New work should follow that project's starter, coordinates, package names, and compatibility guidance rather than assuming the old Spring-maintained starter remains the long-term choice.
- Boot 4 introduced modular starter changes and major dependency generations. Verify third-party integrations against Boot 4 before adding them.

## Rules

1. Prefer the Spring Boot parent POM or `spring-boot-dependencies` BOM for Framework, Data, Security, Batch, Integration, and supporting libraries.
2. Import `spring-cloud-dependencies` only at the release train supported by the selected Boot version.
3. Import the `spring-ai-bom` for the selected Spring AI release. Verify its required Boot line before adding AI starters.
4. Do not combine release trains based on blog-post version numbers.
5. Spring Framework 6 / Boot 3 examples may use different APIs or dependency names from Framework 7 / Boot 4. Label the target line in every example.
6. Check each third-party integration's Boot compatibility and maintenance state before choosing it for a new production service.
7. Record exact JDK, build tool, database, broker, container, and module versions in each runnable lab.
8. For Boot 4 test support, add the matching `spring-boot-starter-<technology>-test` alongside the runtime starter; the general `spring-boot-starter-test` does not contain every technology-specific test module.

## Official compatibility sources

- [Spring Boot 4.2 System Requirements](https://docs.spring.io/spring-boot/system-requirements.html)
- [Spring Boot 4.2 Release Notes](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-4.2-Release-Notes)
- [Spring Boot Deprecated API List](https://docs.spring.io/spring-boot/api/java/deprecated-list.html)
- [Spring Cloud Release Train Reference](https://docs.spring.io/spring-cloud-release/reference/)
- [Spring AI 2.1 Project Setup](https://docs.spring.io/spring-ai/reference/2.1-SNAPSHOT/get-started/project-setup.html) — use the stable 2.1.0 release, not snapshot artifacts.
- [Spring AI OpenAI Chat](https://docs.spring.io/spring-ai/reference/api/chat/openai-chat.html)
- [Spring Framework Reference](https://docs.spring.io/spring-framework/reference/)
- [Spring Projects and Release Calendar](https://spring.io/projects)
