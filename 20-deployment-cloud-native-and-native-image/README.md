# Chapter 20 — Deployment, Cloud-Native Spring, and Native Images

**Stage:** Production engineering  
**Prerequisites:** Complete the previous roadmap stages unless a topic is explicitly optional.

Package, secure, configure, deploy, scale, and upgrade Spring applications on containers and Kubernetes, including AOT and native-image workflows.

## Learning objectives
- [ ] Build layered container images and understand buildpacks.
- [ ] Deploy services with configuration, secrets, probes, resource limits, and graceful shutdown.
- [ ] Understand AOT processing and native-image constraints.
- [ ] Design CI/CD, safe rollout, and rollback strategies.

## Study order
1. Read [theory](theory.md).
2. Trace the relevant [internal workings](internal-working.md).
3. Run and modify the [examples and labs](examples/README.md).
4. Attempt the [exercises](exercises/questions.md).
5. Answer the [question bank](questions/README.md) before reviewing notes.
6. Practise the [interview preparation](interview-preparation.md) prompts aloud.

## Topic map
- Executable JAR, layered JAR, OCI images and Cloud Native Buildpacks
- Docker multi-stage builds, non-root users and image minimization
- Kubernetes Deployment, Service, ConfigMap, Secret and Ingress/Gateway API
- Readiness/liveness/startup probes, resource requests/limits and autoscaling
- External configuration, secret stores and credential rotation
- Spring Boot AOT processing, runtime hints and GraalVM Native Image
- Native-image trade-offs: build time, footprint, startup and reflection constraints
- Blue/green, rolling, canary releases and rollback
- CI/CD quality gates, SBOM, signing, vulnerability scans and supply-chain controls

## Practical labs
1. Containerize Order Service as a non-root image.
2. Deploy to a local Kubernetes cluster with health probes.
3. Build an AOT/native image and document unsupported dynamic features.
4. Create a canary rollout and rollback checklist.

## Completion checklist
- [ ] Explain the chapter without relying on memorized definitions.
- [ ] Draw or describe the execution flow.
- [ ] Run and modify each lab.
- [ ] Complete the exercises and tests.
- [ ] Answer all questions and explain why each answer is correct.
- [ ] Describe one production failure mode and its mitigation.
