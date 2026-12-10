# Spring Data JPA — Persistence Context, Fetching, and Concurrency

## 1. Separate responsibilities
- **Jakarta Persistence:** standard APIs and mapping/transaction semantics.
- **Hibernate:** an ORM implementation of JPA with provider-specific features.
- **Spring Data JPA:** repository abstraction and Spring integration.

A repository interface does not remove the need to understand the persistence context or generated SQL.

## 2. Entity lifecycle
- **Transient:** new object not associated with a persistence context.
- **Managed:** tracked; changes can be detected automatically.
- **Detached:** previously managed, no longer associated.
- **Removed:** scheduled for deletion when the unit of work flushes.

The persistence context is a first-level identity map and unit of work. An entity identity usually maps to one managed instance per persistence context.

## 3. Dirty checking, flush, and commit
Dirty checking compares managed state with its snapshot. At flush Hibernate synchronizes pending changes to SQL. Flush is not commit: SQL may be sent before transaction commit and can still be rolled back.

## 4. Fetch planning and N+1
Lazy relationships can trigger SQL when accessed. Loading a page of parents and triggering a query for each child collection creates N+1.

Possible tools:
- Fetch joins for a specific use case.
- Entity graphs for declared fetch plans.
- DTO projections for read models.
- Batch fetching where appropriate.
- Explicit query design and SQL inspection.

Avoid changing everything to EAGER; this can create large joins and uncontrolled graph traversal.

## 5. Relationship ownership and cascades
The owning side controls the foreign-key update. Keep both sides of bidirectional associations consistent in domain methods. Cascade REMOVE only when lifecycle ownership is real; shared reference entities should not be deleted accidentally.

## 6. Concurrency
- **Optimistic locking:** `@Version` detects conflicting updates.
- **Pessimistic locking:** DB locks serialize selected access but increase contention.
- **Unique constraints:** still enforce invariants under concurrency; a Java pre-check is not race-safe.

## 7. Production persistence
Use versioned migrations. Do not rely on `ddl-auto=update` in production. Inspect SQL and plans, measure pool use, and test production database behaviour.

## Official references
- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/)
- [Hibernate ORM User Guide](https://docs.jboss.org/hibernate/orm/current/userguide/html_single/Hibernate_User_Guide.html)
