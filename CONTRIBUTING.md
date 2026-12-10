# Contributing and Learning Workflow

This repository is a guided learning resource. Each lab should be reproducible, version-labelled, and reviewed for correctness.

## Before opening a change
- State the Spring Boot / Framework / Cloud / AI release line targeted by the material.
- Prefer official Spring documentation and link to the specific reference chapter.
- Keep secrets out of source code and sample configuration.
- Include exact setup and run commands for Windows PowerShell and macOS/Linux when they differ.
- Add tests or a clear explanation when a lab cannot be fully automated.

## Java code standards
- Use constructor injection for mandatory dependencies.
- Add Javadoc to public classes and methods in learning examples.
- Keep controllers thin and use request/response DTOs.
- Validate inputs and return stable error contracts.
- Avoid static mutable state and unexplained framework magic.
- Include logging without sensitive data.

## Chapter acceptance checklist
- [ ] Learning objectives are measurable.
- [ ] Theory explains terminology and design trade-offs.
- [ ] Internal-working notes explain execution/proxy/transaction behaviour.
- [ ] Examples are runnable and version-labelled.
- [ ] Questions are separate from explanations where practical.
- [ ] Exercises progress from basic to advanced.
- [ ] At least one interview scenario is included.
- [ ] Links point to official documentation and are current.
