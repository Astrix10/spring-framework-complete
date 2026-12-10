# Chapter Authoring and Completion Checklist

A chapter is not complete merely because its README lists the subject.

## Minimum content standard
- [ ] State prerequisites and measurable learning outcomes.
- [ ] Explain concepts in the chapter's own words; do not replace theory with a topic list.
- [ ] Include an execution trace, lifecycle, internal mechanism, or request/data flow.
- [ ] Label the exact Spring Boot / Framework / Cloud / AI release line.
- [ ] Link official references for version-sensitive behaviour.
- [ ] Provide a runnable example with exact setup and run commands.
- [ ] Include a test that proves the behaviour being taught.
- [ ] On Spring Boot 4, add the matching `spring-boot-starter-<technology>-test` for the starter under test.
- [ ] Explain a failure mode and a design trade-off.
- [ ] Add progressive exercises and detailed answer explanations.
- [ ] Include production-security notes when data, authentication, external services, or AI tools are involved.

## Suggested chapter package
```text
chapter/
├── README.md
├── theory.md
├── deep-dive.md
├── internal-working.md
├── examples/
├── diagrams/
├── questions/
│   ├── beginner.md
│   ├── intermediate.md
│   ├── advanced.md
│   ├── scenario-based.md
│   └── answers-and-explanations.md
├── exercises/
│   ├── questions.md
│   └── solutions/
└── interview-preparation.md
```

## Completion evidence
Record the commit, JDK/build versions, exact command, test result, exercises completed, and remaining gaps in `PROGRESS.md`. Do not mark a chapter complete based only on reading or successful compilation.
