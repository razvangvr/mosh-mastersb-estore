# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run

```bash
# Start MySQL (required before running the app)
docker-compose up -d

# Build
mvn clean install

# Run
mvn spring-boot:run

# Run tests
mvn test
```

The app runs on `http://localhost:8080`.

## Architecture

Layered Spring Boot REST API:

```
controllers/ → services/ → repositories/ → entities/
                    ↓
                  dtos/ + mappers/
```

- **Controllers** — REST endpoints (no business logic)
- **Services** — `@Transactional` business logic (current focus: transaction isolation)
- **Repositories** — Spring Data JPA with custom `@Query` and `@EntityGraph` to avoid N+1 issues
- **Mappers** — MapStruct for entity ↔ DTO conversion
- **DTOs** — API request/response shapes (some are Java records)

## Database

MySQL 5.7 via Docker on port **3616** (not the standard 3306):
- DB: `store`, user: `estore`, password: `estore`
- Schema managed by **Flyway** migrations in `src/main/resources/db/migration/`
- SQL logging enabled: `spring.jpa.show-sql=true`

Entity relationships:
- `User` → `Address` (OneToMany, cascade PERSIST/REMOVE)
- `User` ↔ `Profile` (OneToOne, cascade REMOVE)
- `User` ↔ `Product` (ManyToMany via `wishlist` join table)
- `Product` → `Category` (ManyToOne, cascade PERSIST)

## Current Focus

Branch `raz-tran-isolation` is exploring JPA transaction isolation levels. Active changes are in:
- `StoreApplication.java` — likely wiring transaction experiments
- `services/ProductService.java` — `@Transactional` methods under study

## Key Patterns

- `@EntityGraph(attributePaths = "category")` on repository methods to eagerly fetch related entities and avoid N+1 queries
- MapStruct mappers handle `category.id → categoryId` flattening for DTOs
- `@Modifying` + `@Query` for bulk update/delete operations
