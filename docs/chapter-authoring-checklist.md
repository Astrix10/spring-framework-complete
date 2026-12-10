# Chapter Authoring and Completion Standard

A chapter is not complete because a folder exists or a README lists the topics. It must teach, demonstrate, test, and assess the capability.

## Required package

- [ ] **Theory:** concept motivation, mental model, prerequisites, terminology, mechanisms, annotated code, design decisions, trade-offs, failure modes, and production implications.
- [ ] **Diagram:** at least one lifecycle/architecture flow and one sequence or data-flow diagram in Mermaid or a maintained image format.
- [ ] **Internal working:** execution trace, framework boundaries, resource ownership, debugging evidence, and failure catalogue.
- [ ] **Runnable example:** source, dependencies, exact commands, expected output, and tests.
- [ ] **Lab:** problem statement, requirements, acceptance criteria, progressive tasks, reference solution, and automated verification.
- [ ] **Interview bank:** conceptual, implementation, debugging, and scenario questions with model answers and explanations.
- [ ] **Version policy:** exact JDK and Spring release line, matching BOMs, and official references for version-sensitive behavior.
- [ ] **Security/operations:** secret handling, input limits, auth boundaries, observability, timeouts, capacity, and recovery where relevant.

## Completion evidence

Record commit SHA, JDK/build versions, exact command, test count/result, exercises completed, and remaining gaps in PROGRESS.md. Do not mark a chapter complete based only on reading, compilation, or a green test from an unrelated module.

## Educational quality review

Reviewers should be able to answer yes to all of these:
1. Could a learner understand the subject without a second tutorial open?
2. Does the material explain why, how, and when—not merely list annotations?
3. Can the learner reproduce the key flow from the diagram?
4. Does every lab have a reference solution and test strategy?
5. Are interview answers technically accurate and discuss failure modes/trade-offs?
6. Are runnable and prose-only artifacts labelled honestly?
