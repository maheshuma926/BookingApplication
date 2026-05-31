# System Blueprint


## Engineering Directives (Mandatory)
Apply these directives to every implementation task.

### Always
- Follow clean architecture boundaries: `controller -> service -> repository`.
- Use strong typing and explicit contracts for APIs and domain models.
- Implement proper error handling with consistent, safe error responses.
- Include logging and observability (structured logs, correlation IDs, metrics/traces where applicable).
- Keep strict separation between frontend and backend codebases.
- Validate all inputs at system boundaries (request, DTO, config, and integration payloads).

### Never
- Never hardcode secrets, credentials, keys, or tokens.
- Never skip validation for request or integration inputs.
- Never mix frontend and backend code in the same module/layer.
- Never expose internal stack traces or sensitive data in API responses or logs.

## 1) Purpose
The Booking App provides secure booking and payment capabilities with auditable financial transactions.
The system must support reliable booking lifecycle management, payment authorization/capture, refund handling, and operational visibility for support/admin users.

## 2) System Objectives
- Deliver a secure and compliant booking + payments platform.
- Maintain complete auditability for all financial and privileged actions.
- Provide predictable API contracts for frontend/backend integration.
- Enforce strict dependency/CVE governance and release gates.
- Keep architecture simple (modular monolith) for initial delivery.

## 3) Authoritative Project Documents
Use these files as source of truth:
- `.copilot/business-requirements.md` -> business behavior and outcomes
- `.copilot/tech-stack.md` -> versions and platform/tooling choices
- `.copilot/guardrails.md` -> security, audit, CVE, and release controls
- `.copilot/coding-guardrails.md` -> coding standards and secure implementation patterns
- `.copilot/tasks/create-backend.md` -> backend build execution plan
- `.copilot/tasks/create-frontend.md` -> frontend build execution plan
- `.copilot/tasks/integrate.md` -> end-to-end integration and release readiness plan

If two docs conflict, resolve by precedence:
1. `business-requirements.md`
2. `guardrails.md`
3. `coding-guardrails.md`
4. `tech-stack.md`
5. task-level files under `.copilot/tasks/`

## 4) High-Level Architecture
- Frontend: Angular web app for customer and admin workflows.
- Backend: Spring Boot REST API with domain services and secure endpoints.
- Data: PostgreSQL for transactional persistence and audit/event storage.
- Payment: External gateway integration via backend abstraction + signed webhooks.
- Observability: Structured logs, metrics, tracing, and audit evidence capture.

Design mode for MVP:
- Modular monolith backend with clear domain boundaries.
- API-first integration via versioned OpenAPI contracts.
- Environment isolation (`dev`, `staging`, `prod`) with separate credentials/data.

## 5) Domain and Data Rules
- Money values must use fixed precision; never floating-point.
- Currency must be explicit (ISO 4217 code).
- Financial history is append-only (no destructive ledger edits).
- Payment and refund operations must be idempotent.
- Server is authoritative for all payable calculations.

## 6) Security Model
- Authentication required for all non-public APIs.
- Authorization enforced with role-based checks for privileged operations.
- Input validation at all API boundaries.
- Secret management via secure store; no secrets in source or client bundles.
- Webhook signature verification and replay protection required.
- Frontend must follow XSS/CSRF/CSP-safe implementation patterns.

## 7) API and Integration Model
- REST APIs are versioned (for example `/api/v1`).
- Backend publishes OpenAPI contract as integration baseline.
- Frontend consumes typed contracts and must not rely on undocumented fields.
- Errors follow a consistent schema with correlation ID.
- Breaking API changes require explicit version strategy.

## 8) Reliability and Operability
- Health/readiness endpoints required.
- Structured logs + request/correlation IDs across services.
- Metrics for booking throughput, payment success, webhook latency, reconciliation lag.
- Alerting for payment anomalies, auth spikes, audit pipeline issues, and CVE gate failures.
- Runbooks required for payment incident response and rollback.

## 9) Quality and Release Gates
A change is releasable only if all conditions are met:
- Functional tests (unit/integration/E2E where applicable) pass.
- Security checks pass (SAST, dependency scan, secret scan).
- No unresolved release-blocking vulnerabilities per CVE policy.
- Auditability and observability requirements are satisfied.
- Documentation is updated (API, setup, behavior changes).

## 10) Compliance and Governance Targets
- PCI DSS controls for payment scope minimization.
- Privacy controls aligned to applicable regulations.
- SOC2-aligned operational controls (change management, access, monitoring).
- Monthly version/security review evidence maintained.

## 11) Delivery Execution Model
- Phase 1: Backend foundation and APIs (`create-backend.md`).
- Phase 2: Frontend foundation and user journeys (`create-frontend.md`).
- Phase 3: End-to-end integration + release hardening (`integrate.md`).

For each phase:
- Implement,
- test,
- security-scan,
- document,
- validate release gates.

## 12) Non-Goals (Current Scope)
- Immediate microservices decomposition.
- Multi-framework frontend strategy.
- Non-relational primary transaction store.

## 13) Definition of System Done
The system is considered ready when:
- Booking, payment, and refund flows work end-to-end in staging.
- Audit logs are complete and queryable for critical actions.
- Reconciliation and operational monitoring are active.
- Security/CVE/compliance gates pass with evidence.
- Runbooks and READMEs are up to date for onboarding and operations.
