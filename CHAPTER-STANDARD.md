# Spring Chapter Authoring Standard

This repository follows the chapter-learning pattern used by **Java Core to Enterprise**: a chapter landing page, learning objectives, ordered study workflow, theory, internal workings, diagrams, complete examples, progressive question banks, exercises with solutions, interview preparation, and a completion checklist.

Spring chapters use the same teaching sequence while adding framework-specific runtime tracing, configuration, integration tests, operational failure modes, and architecture decisions.

## Canonical chapter structure

```text
chapter-name/
├── README.md                         # Chapter landing page and navigation
├── theory.md                         # Concepts, definitions, examples, trade-offs
├── internal-working.md               # Runtime call paths and framework internals
├── diagrams/
│   ├── README.md                     # Diagram index and reading guide
│   └── *.md                          # Mermaid diagrams with explanations
├── examples/
│   ├── README.md                     # Example index and run instructions
│   └── ...                           # Complete source examples or lab links
├── questions/
│   ├── README.md                     # Question-bank index
│   ├── beginner.md                   # 10 questions
│   ├── intermediate.md                # 10 questions
│   ├── advanced.md                    # 10 questions
│   ├── output-based.md                # 10 questions where meaningful
│   ├── scenario-based.md              # 10 questions
│   ├── answers-and-explanations.md    # Reasoned answers, not answer-only keys
│   └── interview-ready-answers.md     # Concise spoken answers and follow-ups
├── exercises/
│   ├── questions.md                  # Progressive practical tasks
│   └── solutions/
│       └── README.md                 # Reference approaches and verification
└── interview-preparation.md          # Revision, mock interview, design drills
```

The repository currently contains a `STUDY-GUIDE.md` entry point in each chapter. During migration, keep it as a compatibility page that links to the new `README.md`; do not break existing links. A chapter may use fewer than 50 questions when a fixed quota would create repetition, but any deviation must be explained in its question index.

## Required chapter README

Every chapter landing page must contain:
1. Chapter number, stage, prerequisites, and version baseline.
2. Measurable learning objectives.
3. Ordered study workflow (theory → internals → diagrams → examples/labs → questions → exercises → interview preparation).
4. A material index linking every file.
5. Question-bank counts and difficulty levels.
6. A completion checklist with observable evidence.

## Theory requirements

- Explain the problem before introducing the Spring API or annotation.
- Define the concept, responsibilities, lifecycle, and relevant contracts.
- Include complete Java examples with imports and configuration context.
- Explain the request/startup/transaction/event path step by step.
- Cover alternatives, limitations, common misconceptions, and failure modes.
- Distinguish Spring Framework, Spring Boot, Spring Data, Spring Security, and Spring Cloud responsibilities.
- Identify version-sensitive behavior and link to the matching official reference.

## Internal-working requirements

Trace actual framework boundaries, not just annotation names. Depending on the chapter, cover:
- bootstrap and bean-definition registration;
- bean creation, dependency resolution, post-processors, lifecycle callbacks;
- proxy creation and method interception;
- servlet filters, DispatcherServlet, handler mapping/adapters, argument resolution, message conversion;
- transaction interception, transaction manager, connection/resource binding, commit and rollback;
- persistence context, flush, SQL generation, database execution;
- security filter chain, authentication, authorization, and security context;
- executor, event loop, Reactor subscription, demand and cancellation;
- message publish/consume, acknowledgement, retry, deduplication and recovery.

Clearly label implementation details that can change between releases. Prefer stable contracts and explain how to inspect the actual version's source or runtime.

## Examples and labs

- Include complete source, imports, configuration, expected output, and exact run commands.
- State JDK, Spring Boot, Spring Framework, database, broker, and container versions as applicable.
- Include a success path and meaningful negative/boundary tests.
- Explain how to debug the example and what evidence should be observed.
- Keep examples small; put multi-component systems under the repository's `labs/` or `projects/` directory.
- A walkthrough is not a runnable project. Mark only projects actually executed in the lab index as verified.

## Question bank and exercises

Use progressive difficulty and avoid trivia-only questions:
- Beginner: vocabulary, purpose, basic API behavior.
- Intermediate: execution flow, configuration, code reading.
- Advanced: internals, edge cases, concurrency, performance and compatibility.
- Output-based: predict behavior from complete Java/Spring snippets.
- Scenario-based: diagnose a failure, choose an approach, defend trade-offs.

Answers must explain reasoning, assumptions, caveats, and likely follow-up questions. Practical exercises should specify requirements, constraints, acceptance criteria, test cases, and hints. Put reference solutions separately so the learner can attempt first.

## SDE3 / Staff extension

Every chapter must include at least:
- one production incident/debugging scenario;
- one architecture decision with two or more alternatives;
- one measurable performance or capacity exercise where relevant;
- one security/reliability consideration;
- one design-review prompt requiring migration, rollout, rollback, and ownership thinking.

Use [STAFF-PREPARATION.md](../STAFF-PREPARATION.md) for the common rubric and [docs/architecture-decision-record-template.md](architecture-decision-record-template.md) for ADRs.

## Completion evidence

Do not mark a chapter complete by reading alone. Record:
- commit or source revision;
- JDK and framework versions;
- commands and test results;
- diagrams recreated from memory;
- question/exercise scores and gaps;
- project evidence, measurements, and incident/debugging notes;
- ADR or design-review outcome.

Update the root [PROGRESS.md](../PROGRESS.md) only after the evidence exists.
