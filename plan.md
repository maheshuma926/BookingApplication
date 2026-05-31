# App Build Plan

This file is the execution plan for building the Booking App.

## 1) Source of Truth
Follow these documents in order:
1. `.copilot/business-requirements.md`
2. `.copilot/guardrails.md`
3. `.copilot/coding-guardrails.md`
4. `.copilot/tech-stack.md`
5. `.copilot/tasks/create-backend.md`
6. `.copilot/tasks/create-frontend.md`
7. `.copilot/tasks/integrate.md`
8. `.copilot/native-bridge-contract.md`

## 2) Objectives
- Deliver a secure, auditable booking + payment app.
- Keep backend/frontend separation strict.
- Enforce CVE/security gates before release.
- Support browser mode and Android WebView bridge mode.

## 3) Phase Plan

### Phase 0 - Foundation and Setup
- [ ] Confirm runtime/tooling versions from `.copilot/tech-stack.md`.
- [ ] Finalize project structure and branch strategy.
- [ ] Configure CI baseline (build, test, lint, security scans).
- [ ] Add environment template files and secret-management approach.

**Deliverables**
- CI pipeline skeleton
- Environment/config templates
- Initial README notes for local setup

### Phase 1 - Backend Implementation
- [ ] Scaffold Spring Boot app in `backend/`.
- [ ] Implement clean layers: controller -> service -> repository.
- [ ] Add auth, validation, role checks, and global error handling.
- [ ] Implement bookings, payments, refunds APIs.
- [ ] Implement idempotency and webhook verification.
- [ ] Add audit events and observability instrumentation.
- [ ] Add Docker support (`Dockerfile`, `.dockerignore`, compose setup).
- [ ] Add tests (unit + integration + security-negative cases).

**Deliverables**
- Versioned REST API (`/api/v1`)
- OpenAPI contract
- Passing backend test suite
- Dockerized backend runtime for local development

### Phase 2 - Frontend Implementation
- [ ] Scaffold Angular app in `frontend/` with strict settings.
- [ ] Implement auth, booking, payment, refund user journeys.
- [ ] Implement typed API client layer and error mapping.
- [ ] Add secure frontend patterns (XSS/CSRF/CSP-safe usage).
- [ ] Implement WebView bridge adapter per `.copilot/native-bridge-contract.md`.
- [ ] Add unit and E2E tests.

**Deliverables**
- Browser-ready frontend
- WebView bridge-ready frontend
- Passing frontend unit/E2E checks

### Phase 3 - Integration
- [ ] Wire frontend to backend environments.
- [ ] Validate contract compatibility and error model.
- [ ] Run end-to-end flows: login, booking, payment, refund.
- [ ] Verify webhook-driven payment status propagation.
- [ ] Verify bridge flows (ready, context, token, payment callback, deep link).

**Deliverables**
- End-to-end working staging build
- Integration verification report

### Phase 4 - Security, Compliance, and Hardening
- [ ] Resolve scan findings per CVE SLAs.
- [ ] Validate audit completeness and reconciliation process.
- [ ] Verify no hardcoded secrets and no sensitive log leakage.
- [ ] Finalize runbooks (incident, rollback, reconciliation).

**Deliverables**
- Security sign-off checklist
- Operational runbooks
- Release candidate approval package

## 4) Quality Gates (Must Pass)
- [ ] Build and tests pass for backend and frontend.
- [ ] SAST/dependency/secret scans pass policy thresholds.
- [ ] No unresolved Critical/High vulnerabilities without approved exception.
- [ ] Auditability and observability evidence is present.
- [ ] Documentation is updated (`README.md`, API notes, task docs).

## 5) Definition of Done
The app is done when:
- Booking, payment, and refund flows are stable in staging.
- Audit and reconciliation controls are operational.
- WebView bridge contract is implemented and validated.
- Release gates pass with evidence.

## 6) Suggested Execution Order (Short)
1. Backend core + DB + auth
2. Frontend core + auth + booking
3. Payment/refund end-to-end
4. Native bridge integration
5. Security hardening and release prep

