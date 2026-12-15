# Enterprise Service Management & Workflow Platform

Full-stack ITSM application: employees raise tickets, agents resolve them, admins manage users, SLAs and reports.
Stack: React + TypeScript, Spring Boot 3 (Java 21), PostgreSQL 16, Flyway, Docker Compose.

Status: **foundation skeleton** (health check, first migration). See `docs/implementation-log.md`.

## Prerequisites
Java 21, Maven 3.9+, Node 22 LTS, Docker with Compose v2 (or a local PostgreSQL 16).

## Run everything with Docker
```bash
cp .env.example .env        # then edit POSTGRES_PASSWORD
docker compose up --build
```
Frontend: http://localhost:3000 · Backend: http://localhost:8080/api/health · Swagger: http://localhost:8080/swagger-ui.html

## Run for development
```bash
docker compose up -d db                       # database only
cd backend
export DB_PASSWORD=change-me                  # must match .env
mvn spring-boot:run                           # Flyway runs V1 on startup

cd ../frontend
npm install
npm run dev                                   # http://localhost:5173, proxies /api to :8080
```

## Tests
```bash
cd backend && mvn test
cd frontend && npm test
```

## Layout notes
- Flyway migrations: `backend/src/main/resources/db/migration/`
- `database/`: non-migration material only (ERD source, optional demo seed SQL)
- `tests/`: reserved for Playwright end-to-end tests

## Troubleshooting
- Backend fails with "password authentication failed": `DB_PASSWORD` must equal `POSTGRES_PASSWORD`.
- Port already in use: change `DB_PORT`, `BACKEND_PORT` or `FRONTEND_PORT` in `.env`.
