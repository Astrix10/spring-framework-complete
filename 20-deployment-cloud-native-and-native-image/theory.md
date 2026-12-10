# Deployment, Cloud-Native Spring, and Native Images — Theory

## Purpose

Package, secure, configure, deploy, scale, and upgrade Spring applications on containers and Kubernetes, including AOT and native-image workflows.

## Core concepts
- Executable JAR, layered JAR, OCI images and Cloud Native Buildpacks
- Docker multi-stage builds, non-root users and image minimization
- Kubernetes Deployment, Service, ConfigMap, Secret and Ingress/Gateway API
- Readiness/liveness/startup probes, resource requests/limits and autoscaling
- External configuration, secret stores and credential rotation
- Spring Boot AOT processing, runtime hints and GraalVM Native Image
- Native-image trade-offs: build time, footprint, startup and reflection constraints
- Blue/green, rolling, canary releases and rollback
- CI/CD quality gates, SBOM, signing, vulnerability scans and supply-chain controls

## Execution model

AOT processing moves some discovery work to build time and generates metadata or code needed by native compilation. Dynamic reflection, proxies, resources, and serialization may need runtime hints. Native images trade a different build and diagnostic profile for faster startup and lower memory in suitable workloads.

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

AOT processing moves some discovery work to build time and generates metadata or code needed by native compilation. Dynamic reflection, proxies, resources, and serialization may need runtime hints. Native images trade a different build and diagnostic profile for faster startup and lower memory in suitable workloads.
