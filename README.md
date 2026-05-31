# Rules for AI-generated code

## Run Backend First
```powershell
Set-Location "backend"
mvn spring-boot:run
```

## Always
- Follow `.copilot/*.md` strictly.
- Use `.copilot/tech-stack.md` as the single source of truth for stack and versions.
- Keep frontend and backend code separate.
- Follow clean architecture boundaries (`controller -> service -> repository`) for backend code.
- Add input validation at all request and integration boundaries.
- Use strong typing and explicit DTO/contracts.
- Implement safe error handling with consistent error responses.
- Add structured logging and correlation IDs for traceability.
- Write tests for new logic and changed behavior.
- Keep API contracts versioned and backward compatible unless intentionally version-bumped.

## Never
- Do not deviate from the defined tech stack.
- Never hardcode secrets, API keys, passwords, or tokens.
- Never skip validation for user input, webhooks, or bridge payloads.
- Never mix frontend UI logic with backend/domain logic.
- Never expose stack traces, secrets, or sensitive PII in responses/logs.
- Never bypass security controls to make code "work quickly".
- Never ignore critical/high security findings without a tracked exception.

## Completion Checklist (before marking done)
- Tests pass for changed areas.
- Security checks pass (lint/SAST/dependency/secret scans as applicable).
- No unresolved release-blocking CVEs.
- Documentation is updated (`README`, task docs, API contract notes).
- Changes remain aligned with `.copilot/guardrails.md` and `.copilot/coding-guardrails.md`.

