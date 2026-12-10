# Spring MVC and REST APIs — Architecture and Execution Diagrams

The diagrams use Mermaid and render on GitHub. Read from left to right. Redraw them from memory during revision.

## Main lifecycle / request flow

```mermaid
flowchart LR
  N0["HTTP client"]
  N1["servlet container"]
  N2["DispatcherServlet"]
  N3["HandlerMapping"]
  N4["HandlerAdapter"]
  N5["argument resolvers/message converters"]
  N6["controller"]
  N7["return-value handlers"]
  N8["response converter"]
  N9["HTTP response"]
  N0 --> N1
  N1 --> N2
  N2 --> N3
  N3 --> N4
  N4 --> N5
  N5 --> N6
  N6 --> N7
  N7 --> N8
  N8 --> N9
```

## Sequence view

```mermaid
sequenceDiagram
    autonumber
    actor Caller
    participant Entry as Framework entry point
    participant Core as Chapter core component
    participant Resource as Managed resource / dependency
    Caller->>Entry: invoke operation
    Entry->>Core: resolve, dispatch, or intercept
    Core->>Resource: perform bounded work
    Resource-->>Core: result or failure
    Core-->>Entry: map result / apply policy
    Entry-->>Caller: response or completion signal
```

## How to explain the diagram

1. Name the entry point and the first framework component.
2. Describe the middle steps and who owns each transition.
3. Identify the point where state or an external resource is touched.
4. Explain what happens on failure and how duplicate/retry behavior is controlled.
5. State what evidence would prove that the flow is healthy.
