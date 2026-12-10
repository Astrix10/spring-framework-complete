# Spring Boot — Auto-Configuration, Startup, and Configuration

## 1. What Boot adds
Spring Boot builds on Spring Framework with curated dependency management, starters, auto-configuration, executable packaging, externalized configuration, and production integrations. It does not replace the IoC container or MVC.

## 2. Startup, conceptually
1. `SpringApplication` determines application type and prepares the Environment.
2. Config data and property sources load.
3. An appropriate ApplicationContext is created.
4. Application and auto-configuration bean definitions are registered.
5. Conditions evaluate against classpath, properties, and existing beans.
6. The context refreshes and singleton beans are created.
7. Application runners execute and the application enters its running state.

## 3. Auto-configuration is conditional bean configuration
Conditions include class presence, property values, and missing/present beans. A user-defined bean commonly makes a default auto-configured bean back off. This is an intended extension point.

Debug with `--debug`, inspect the condition evaluation report, dependency tree, active profiles, and effective Environment before excluding broad auto-configuration classes.

## 4. Configuration precedence and secrets
The same property may come from packaged config, profile-specific config, environment variables, JVM properties, command-line arguments, or test overrides. Consult the documented order rather than guessing.

Prefer typed configuration:
```java
@ConfigurationProperties(prefix = "orders")
@Validated
public record OrderProperties(@NotBlank String currency, @Min(1) int maximumLines) { }
```

Keep secrets in environment/secret stores, not committed YAML. Do not expose Actuator `env` or `configprops` indiscriminately.

## 5. Actuator and health
Actuator endpoints are operational interfaces. Expose only what operators need, on an appropriately protected management interface. Readiness and liveness answer different questions: readiness may depend on critical dependencies; liveness should not restart a process for every recoverable downstream outage.

## 6. Packaging
Executable JARs, layered images, buildpacks, containers, AOT, and native images have different startup, memory, diagnostics, and deployment trade-offs. Record the target JDK, base image, build tool, and runtime constraints.

## Official references
- [Externalized Configuration](https://docs.spring.io/spring-boot/reference/features/external-config.html)
- [Auto-configuration](https://docs.spring.io/spring-boot/reference/using/auto-configuration.html)
- [Actuator](https://docs.spring.io/spring-boot/reference/actuator/index.html)
