# DeployGuard

**Deployment and release intelligence platform.**

DeployGuard helps engineering teams understand what changed, when it changed, and whether a release is healthy. It brings CI/CD events, deployment history, health checks, and release analytics into one place.

> **Current status:** Phase 1 foundation scaffold. GitHub Actions ingestion, automated health evaluation, rollback recommendations, and advanced analytics are planned phases—not implemented capabilities yet.

## Phase 1 scope

- Spring Boot 3 / Java 21 backend foundation
- React + TypeScript frontend foundation
- PostgreSQL persistence with Flyway migrations
- Redis service for future event processing and caching
- Docker Compose local infrastructure
- Health and readiness endpoints
- Initial project and deployment APIs
- GitHub Actions CI for backend and frontend

## Architecture

```text
React + TypeScript (Vite)
          |
          | REST / JSON
          v
Spring Boot API (Java 21)
   |          |          |
   v          v          v
Projects  Deployments  Health API
   |
   v
PostgreSQL  <---->  Redis
```

## Prerequisites

- Java 21
- Maven 3.9+ (or use the Maven wrapper once generated)
- Node.js 20+ and npm
- Docker + Docker Compose

## Run locally

### 1. Start infrastructure

```bash
docker compose up -d postgres redis
```

### 2. Start the backend

```bash
cd backend
mvn spring-boot:run
```

Backend: `http://localhost:8080`

Useful endpoints:

```bash
curl http://localhost:8080/actuator/health
curl http://localhost:8080/api/v1/health
curl http://localhost:8080/api/v1/projects
curl http://localhost:8080/api/v1/deployments
```

### 3. Start the frontend

In another terminal:

```bash
cd frontend
npm install
npm run dev
```

Frontend: `http://localhost:5173`

## Configuration

Backend configuration is environment-based. Defaults are intended for local development only.

| Variable | Default | Purpose |
|---|---|---|
| `DB_HOST` | `localhost` | PostgreSQL host |
| `DB_PORT` | `5432` | PostgreSQL port |
| `DB_NAME` | `deployguard` | Database name |
| `DB_USER` | `deployguard` | Local database user |
| `DB_PASSWORD` | `deployguard_local_only` | Local database password |
| `REDIS_HOST` | `localhost` | Redis host |
| `REDIS_PORT` | `6379` | Redis port |

Do not use the example credentials in shared or production environments. Never commit secrets, access tokens, or webhook signing secrets.

## API overview

| Method | Endpoint | Purpose |
|---|---|---|
| `GET` | `/api/v1/health` | Application health |
| `GET` | `/api/v1/projects` | List projects |
| `POST` | `/api/v1/projects` | Create a project |
| `GET` | `/api/v1/deployments` | List deployments |
| `POST` | `/api/v1/deployments` | Record a deployment |

API documentation will be added in a later phase.

## Roadmap

- [x] Phase 1: repository, service, persistence, and UI foundation
- [ ] Phase 2: GitHub App / webhook integration and workflow run ingestion
- [ ] Phase 3: deployment lifecycle, environments, and release timelines
- [ ] Phase 4: health checks, metrics ingestion, and post-deploy verification
- [ ] Phase 5: release intelligence, anomaly detection, and risk scoring
- [ ] Phase 6: approval-gated remediation and rollback workflows
- [ ] Phase 7: audit, security hardening, observability, and production deployment

## Development principles

- Make deployment state explicit and auditable.
- Prefer evidence-backed health assessments over opaque release scores.
- Never trigger destructive remediation without explicit authorization.
- Keep integrations least-privileged and secrets outside source control.
- Treat missing telemetry as unknown—not healthy.
- Ship in small, tested, reviewable increments.
- Ensure every operational decision is traceable, explainable, and governed by clear safeguards.
- 

## Contributing

Contributions are welcome. Please open an issue before large changes, use feature branches, add tests, and include verification steps in pull requests. See [CONTRIBUTING.md](CONTRIBUTING.md).

## License

No license has been selected yet. Until a license is added, standard copyright restrictions apply; do not assume the code is open for reuse or redistribution.
