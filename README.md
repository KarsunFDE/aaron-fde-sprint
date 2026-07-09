# Commander Deckbuilder — FDE Sprint

Full-stack Commander (EDH) deck builder. See `SCOPE.md` for the product scope and schema.

**Stack:** Spring Boot 3.5 (Java 21) · React 19 + TypeScript (Vite) · PostgreSQL 16 · Docker Compose

## Layout

```
backend/    Spring Boot REST API (Maven, Flyway migrations in src/main/resources/db/migration)
frontend/   React + TS app (Vite dev server)
prompts/    Sprint phase prompts
SCOPE.md    Phase 1 product scope
```

## Run everything (Docker)

```
docker compose up --build
```

First build takes a few minutes (Maven downloads inside Docker).

| Service  | URL                    |
|----------|------------------------|
| Frontend | http://localhost:5173  |
| API      | http://localhost:8080  |
| Postgres | localhost:5432 (`deckbuilder` / `deckbuilder`) |

Try: `http://localhost:8080/api/decks` and the frontend deck list.

## Dev loop (faster iteration)

Run only the database in Docker, everything else on the host:

```
docker compose up db
```

Backend (new terminal):

```
cd backend
.\mvnw.cmd spring-boot:run
```

Frontend (new terminal):

```
cd frontend
npm install
npm run dev
```

## Notes

- Flyway runs migrations on backend startup: `V1__init.sql` (schema), `V2__seed.sql` (starter data).
- The seeded catalog is a small starter set; the real Scryfall `oracle_cards` bulk import is a Phase 3 feature.
- SQL statements are logged (`spring.jpa.show-sql=true`) — read them.
