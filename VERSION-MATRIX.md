# Version Matrix and Compatibility Policy

**Checked on:** 11 December 2026. Release versions move; re-check official release pages before upgrading or starting a long-lived production project.

## Learning baseline

| Component | Baseline observed | Compatibility note |
|---|---:|---|
| Java | 21 | Recommended learning JDK for this repository. |
| Spring Boot | 4.2.0 | Official requirements say Java 17+ and Spring Framework 7.1.0+. |
| Spring Framework | 7.1.0 | Framework reference lists 7.1.0 as a stable line. |
| Spring Cloud | 2026.0.0 | Official train reference lists Spring Boot 4.2.0 as supported. |
| Spring AI | 2.1.0 | Spring AI 2.1.x requires Spring Boot 4.2.x and Java 17+. |
| Spring Data | 2026.1.x train | Let Spring Boot dependency management select compatible module versions; do not pin an individual module without checking the matrix. |
| Spring Security | 7.2.x line | Use Boot dependency management unless a documented override is required. |
| Spring Batch | 6.1.x line | Verify Boot-managed version and migration notes when upgrading. |

## Rules

1. Prefer the Spring Boot parent POM or `spring-boot-dependencies` BOM for Spring Framework, Spring Data, Security, Batch, Integration, and supporting libraries.
2. Import `spring-cloud-dependencies` only at the release train supported by the selected Spring Boot version.
3. Import the `spring-ai-bom` for the selected Spring AI release. Verify its required Boot line before adding AI starters.
4. Do not copy versions from unrelated blog posts or combine random release trains.
5. Spring Framework 6 / Boot 3 examples may use different APIs or dependency names from Framework 7 / Boot 4. Label the target line in every example.
6. Spring Cloud OpenFeign and other integrations must be checked against their current support and maintenance status before choosing them for a new production service.
7. Record the exact JDK, build tool, database, container, and module versions in each runnable lab.

## Official compatibility sources

- [Spring Boot System Requirements](https://docs.spring.io/spring-boot/system-requirements.html)
- [Spring Cloud Release Train Reference](https://docs.spring.io/spring-cloud-release/reference/index.html)
- [Spring AI Project Setup](https://docs.spring.io/spring-ai/reference/getting-started.html)
- [Spring AI Modules and Starters](https://docs.spring.io/spring-ai/reference/2.1-SNAPSHOT/reference/modules.html)
- [Spring Framework Reference](https://docs.spring.io/spring-framework/reference/)
- [Spring Projects and Release Calendar](https://spring.io/projects)
