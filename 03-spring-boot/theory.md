# Spring Boot — Theory

## Purpose

Build production-oriented applications with starters, auto-configuration, configuration properties, profiles, Actuator, logging, packaging, and build-time/runtime features.

## Core concepts
- Spring Initializr, @SpringBootApplication, SpringApplication, application startup
- Starter dependencies, dependency management, BOMs, auto-configuration imports
- Conditional configuration: @ConditionalOnClass, @ConditionalOnMissingBean, property conditions
- Auto-configuration diagnostics and condition evaluation report
- Externalized configuration: properties, YAML, environment, command line, config trees
- @ConfigurationProperties, validation, relaxed binding, immutable configuration
- Profiles, profile groups, profile-specific files, precedence and secrets
- Logging, log levels, structured logs, tracing correlation
- Actuator endpoints, health groups, metrics, info, env/configprops exposure controls
- Packaging executable JARs, layered archives, buildpacks, Docker, AOT and native-image overview

## Execution model

Boot builds an ApplicationContext, applies auto-configuration based on the classpath and environment, and uses conditional bean definitions that back off when application-defined beans take precedence. Auto-configuration is configuration, not magic: inspect the condition evaluation report and dependency tree when behaviour is unexpected.

## Design and implementation guidance

- Keep framework boundaries explicit and separate transport, application, domain, persistence, and integration responsibilities.
- Make failure behaviour visible: timeouts, retries, transaction boundaries, validation, and error contracts must be intentional.
- Keep configuration external and typed. Never store secrets in source control.
- Add tests at the boundary where behaviour matters, using real infrastructure where the infrastructure itself is under test.

## Common mistakes

- Treating an annotation as magic without understanding the container, proxy, lifecycle, or execution boundary behind it.
- Mixing dependency versions instead of using the compatible BOM or release train.
- Putting all business logic in controllers or repository interfaces.
- Assuming an in-memory test proves production database, broker, or cloud behaviour.
- Logging credentials, personal data, tokens, or untrusted prompts.

## Key takeaway

Boot builds an ApplicationContext, applies auto-configuration based on the classpath and environment, and uses conditional bean definitions that back off when application-defined beans take precedence. Auto-configuration is configuration, not magic: inspect the condition evaluation report and dependency tree when behaviour is unexpected.
