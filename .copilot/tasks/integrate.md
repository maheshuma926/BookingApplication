# Task: Integrate Backend + Frontend

## Goal
Integrate the Booking App backend and frontend into one secure, testable, release-ready system with auditable booking and payment flows.

## Source of Truth Documents
Use these documents as authoritative references during integration:
- `.copilot/tech-stack.md` for versions and tooling
- `.copilot/guardrails.md` for security/audit/CVE gates
- `.copilot/coding-guardrails.md` for implementation standards
- `.copilot/tasks/create-backend.md` for backend deliverables
- `.copilot/tasks/create-frontend.md` for frontend deliverables
- `.copilot/native-bridge-contract.md` for WebView/native bridge contract

Do not redefine conflicting versions or policies in this file.

## Integration Scope
- In scope:
  - API contract alignment between backend and frontend
  - Environment and configuration wiring
  - Auth/session integration
  - Booking/payment/refund flow integration
  - Webhook-to-UI state propagation for payment outcomes
  - End-to-end test and release gate validation
- Out of scope:
  - New feature design outside existing task definitions
  - Major architecture changes (for example microservices split)

## Integration Checklist
- [ ] Finalize and publish OpenAPI contract from backend.
- [ ] Generate or hand-maintain typed frontend API clients from OpenAPI.
- [ ] Align DTOs, enums, and error codes between backend and frontend.
- [ ] Define canonical error model (`code`, `message`, `details`, `correlationId`).
- [ ] Wire frontend `environment` config to backend base URL and API version path.
- [ ] Enable CORS policy for approved frontend origins only.
- [ ] Implement correlation ID propagation:
  - frontend adds request ID header,
  - backend returns/propagates correlation ID in responses and logs.
- [ ] Validate auth flow integration:
  - login/logout,
  - protected route access,
  - token expiration handling,
  - unauthorized/forbidden UX handling.
- [ ] Integrate booking flow end-to-end:
  - create booking,
  - list booking,
  - booking detail state consistency.
- [ ] Integrate payment flow end-to-end:
  - payment initiation from frontend,
  - backend gateway interaction,
  - webhook status update,
  - frontend confirmation/failure display.
- [ ] Integrate refund flow:
  - submit refund request,
  - status polling/refresh,
  - user-visible outcome states.
- [ ] Validate Android WebView bridge integration:
  - frontend detects and handshakes with native bridge,
  - app context exchange works,
  - auth token handoff works,
  - deep link and payment result callbacks are handled safely.
- [ ] Confirm idempotency behavior for payment/refund retries from UI.
- [ ] Validate audit event emission for all critical actions.
- [ ] Validate money consistency rules:
  - server-side amount computation,
  - fixed-precision monetary handling,
  - no mutable ledger history.

## API Contract and Error Mapping Rules
- All UI-facing APIs must be versioned (`/api/v1`).
- Frontend must not depend on undocumented fields.
- Backend must not return stack traces to clients.
- Frontend must map backend error codes to user-safe messages.
- Breaking API changes require version bump or compatibility layer.

## Security Integration Gates (Must Pass)
- [ ] All non-public endpoints enforce authentication and authorization.
- [ ] Frontend route guards match backend authorization model.
- [ ] CSRF protections are active when cookies/session auth is used.
- [ ] XSS-safe rendering verified (no unsafe dynamic HTML injection).
- [ ] Payment webhook signature verification enabled and tested.
- [ ] No secrets present in frontend bundle, source, or logs.
- [ ] Native bridge accepts only allowlisted event types and valid message schema.
- [ ] Invalid bridge payloads fail safely with no code execution or secret leakage.
- [ ] Dependency scans report no unresolved Critical/High findings.

## Observability and Audit Integration
- [ ] Request/correlation IDs visible in frontend error telemetry and backend logs.
- [ ] Structured backend logs include actor, action, outcome, resource identifiers.
- [ ] Audit events produced for login, booking, payment, refund, and admin actions.
- [ ] Metrics dashboards available for:
  - payment success/failure rate,
  - webhook processing latency,
  - reconciliation lag,
  - auth failure rates.
- [ ] Alerts configured for payment anomalies and audit pipeline failures.

## Test Strategy
- [ ] Contract tests between frontend API adapters and backend endpoints.
- [ ] Integration tests for backend API + database.
- [ ] Frontend unit tests for forms, guards, and error mapping.
- [ ] E2E tests for key journeys:
  - login
  - create booking
  - initiate payment
  - payment success/failure
  - request refund
- [ ] WebView bridge tests:
  - no-bridge browser fallback,
  - bridge handshake success,
  - malformed bridge message rejection,
  - timeout/retry behavior.
- [ ] Negative tests:
  - invalid payloads
  - unauthorized access
  - duplicate payment/refund requests (idempotency)
  - expired token behavior

## Suggested Verification Commands (PowerShell)
```powershell
# Terminal 1: backend
Set-Location "backend"
mvn clean test
mvn spring-boot:run
```

```powershell
# Terminal 2: frontend
Set-Location "frontend"
npm install
npm test
npm start
```

```powershell
# Optional E2E run (from frontend)
Set-Location "frontend"
npx playwright test
```

## Release Readiness Checklist
- [ ] Backend and frontend builds pass in CI.
- [ ] All integration and E2E tests pass.
- [ ] Security and CVE policies pass per guardrails.
- [ ] Audit and observability evidence captured for release.
- [ ] OpenAPI and user-facing docs updated.
- [ ] Rollback plan verified for deployment.

## Definition of Done
- [ ] Core booking and payment flows work end-to-end in staging.
- [ ] Payment webhook updates are reflected correctly in UI and backend state.
- [ ] Audit records are complete for all critical business actions.
- [ ] No unresolved release-blocking security findings.
- [ ] Integration notes and runbook are documented in project READMEs.

