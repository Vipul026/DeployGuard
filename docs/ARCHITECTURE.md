# Architecture notes

Phase 1 is a modular monolith: one Spring Boot deployable with domain packages for projects and deployments. This keeps the first iteration operationally simple while preserving clear boundaries.

## Initial domain boundaries

- Projects: repositories and service ownership metadata.
- Deployments: immutable records of release attempts and target environments.
- Pipelines (Phase 2): provider workflow runs and jobs.
- Monitoring (Phase 4): post-deployment checks and telemetry observations.
- Intelligence (Phase 5): evidence-based release risk and anomaly analysis.

## Safety invariants

- A missing health signal is `UNKNOWN`, not `HEALTHY`.
- Ingestion events must be authenticated and deduplicated when provider integrations arrive.
- Remediation is out of scope until an approval and audit model exists.
