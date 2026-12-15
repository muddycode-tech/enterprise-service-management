# Implementation log

## Decisions (kickoff)
| Topic | Decision |
|---|---|
| Codebase | Clean start in this repo |
| Versions | Java 21, Spring Boot 3.3.5, Node 22 LTS, PostgreSQL 16 |
| Accounts | Admin-created only; seeded admin to bootstrap (not yet built) |
| Teams | Single support queue for MVP |
| SLA clock | 24x7 calendar time, demo policies, no pause conditions |
| Attachments | Local volume behind a storage interface (P1) |
| Roles | `user_roles` many-to-many in schema; one role per user enforced in service layer |
| Token strategy | HttpOnly SameSite cookie (planned); CSRF to be revisited then |

## Milestone 0: skeleton
Completed (written): backend project, `/api/health`, Flyway V1 (roles, users, user_roles), frontend status page, Dockerfiles, Compose, README.
Verified: see the verification section in the chat handoff.
Not yet verified: anything requiring Maven, Docker or PostgreSQL.

## Next
1. Seeded admin + BCrypt password hashing
2. `POST /api/auth/login`, `GET /api/auth/me`, JWT filter, RBAC
3. Ticket model migration (V2) and ticket create/list
