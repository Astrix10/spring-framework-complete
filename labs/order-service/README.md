# Lab — Spring Boot Order Service

A runnable starter application covering Spring Boot, Spring MVC, request validation, Spring Data JPA, H2, service-layer transactions, Problem Details, and a Spring context integration test.

## Requirements
- JDK 21
- Maven 3.6.3+ (or use a Maven Wrapper after generating one locally)

## Run

```bash
mvn spring-boot:run
```

PowerShell uses the same command if Maven is on PATH. Then:

```bash
curl http://localhost:8080/api/orders
```

Create an order:

```bash
curl -i -X POST http://localhost:8080/api/orders   -H "Content-Type: application/json"   -d '{"customerName":"Ada Lovelace","totalAmount":125.50}'
```

Fetch the returned resource using the `Location` header or `GET /api/orders/{id}`.

## Verify

```bash
mvn test
```

## Deliberate teaching limitations
- H2 is in-memory; records disappear when the application stops.
- No authentication is configured in this first lab. Add Spring Security in Chapter 10.
- There is no migration tool yet. Add Flyway or Liquibase before using PostgreSQL.
- The list endpoint is intentionally simple; add `Pageable`, sorting and filtering in the exercises.
- The `example.invalid` ProblemDetail type URI is a placeholder URI namespace, not a public endpoint.

## Exercises
1. Add pagination and filtering by customer name.
2. Add an order status enum and legal state transitions.
3. Add optimistic locking with `@Version` and a conflict response.
4. Replace H2 with PostgreSQL and add Flyway migrations.
5. Add method security and integration tests in the security chapter.
