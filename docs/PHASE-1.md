# Phase 1 — Foundation

## Goal

Establish a runnable monorepo foundation for DeployGuard without pretending that CI/CD ingestion or release intelligence is already available.

## Deliverables

- Java 21 / Spring Boot API
- React / TypeScript / Vite UI
- PostgreSQL schema managed by Flyway
- Redis local service
- Docker Compose infrastructure
- Basic project and deployment CRUD foundations
- CI checks for backend and frontend

## Acceptance checklist

- [ ] `docker compose up -d postgres redis` starts local infrastructure.
- [ ] Backend starts and reports healthy.
- [ ] Flyway applies the initial schema.
- [ ] Project API can create and list projects.
- [ ] Deployment API can record and list deployments.
- [ ] Frontend starts and displays the DeployGuard foundation screen.
- [ ] CI runs backend tests and frontend build.

## Explicit non-goals

Phase 1 does not connect to GitHub, execute deployments, evaluate production health, or perform rollback actions.
