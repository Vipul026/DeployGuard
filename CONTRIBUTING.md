# Contributing to DeployGuard

Thanks for helping improve DeployGuard.

## Workflow

1. Open an issue describing the bug or proposed change.
2. Create a branch from `main` (`feat/...`, `fix/...`, `docs/...`).
3. Keep changes focused and add tests where practical.
4. Run backend and frontend checks.
5. Open a pull request with context, screenshots (for UI changes), and test evidence.

## Engineering expectations

- Do not commit secrets, tokens, production URLs, or real customer data.
- Keep API contracts backward-compatible where possible.
- Treat unknown deployment health as unknown, never automatically healthy.
- Any future remediation or rollback action must require explicit authorization and leave an audit record.


Never expose secrets or passwords.
