# Chapter 03 — Spring Boot

**Stage:** Application platform  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Build production-oriented applications with starters, auto-configuration, configuration properties, profiles, Actuator, logging, packaging, and build-time/runtime features.

## Learning objectives
- [ ] Explain how Boot auto-configuration and conditional configuration work.
- [ ] Use starters and dependency management without version conflicts.
- [ ] Configure applications safely across local, test, staging, and production environments.
- [ ] Inspect health, metrics, environment, configuration, and startup behaviour using Actuator.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Deep dive

Read the [deep dive](deep-dive.md) for Application startup, conditional auto-configuration, configuration precedence, and Actuator safety.

## Topic map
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

## Practical labs
1. Build the starter Order Service in /labs/order-service.
2. Create type-safe @ConfigurationProperties and validate required settings.
3. Add a custom Actuator health indicator.
4. Compare local and production profile settings without committing secrets.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
