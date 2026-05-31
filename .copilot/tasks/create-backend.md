# Task: Create Backend

## Goal
Build a production-ready Spring Boot backend for the Booking App with secure auth, auditable financial flows, and payment gateway integration.

## Scope
- In scope:
  - REST APIs for auth, users, bookings, payments, refunds, and admin reporting
  - PostgreSQL persistence with schema migrations
  - Audit logging, idempotency, and ledger-safe transaction handling
  - OpenAPI documentation and test coverage
- Out of scope (for this task):
  - Frontend implementation
  - Microservices split
  - Multi-region failover design

## Stack Source of Truth
Use `.copilot/tech-stack.md` as the authoritative source for:
- backend language/runtime version,
- Spring Boot version,
- build tooling,
- database and migration tooling,
- testing and observability libraries.

Do not redefine or hardcode conflicting versions in this task file.

## Implementation Checklist
- [ ] Scaffold backend app under `backend/` with Spring Boot initializer.
- [ ] Create base package structure:
  - `controller`
  - `service`
  - `repository`
  - `domain` / `entity`
  - `dto`
  - `mapper`
  - `config`
  - `security`
  - `audit`
  - `exception`
- [ ] Add dependencies for web, security, validation, data-jpa, actuator, openapi, flyway, testcontainers.
- [ ] Configure environment profiles: `dev`, `staging`, `prod`.
- [ ] Add DB migrations for core tables:
  - users/roles
  - bookings
  - payments
  - ledger_entries (double-entry)
  - refunds
  - audit_events
  - idempotency_keys
- [ ] Implement auth and authorization:
  - JWT validation
  - RBAC roles (`USER`, `ADMIN`, `SUPPORT`)
  - method-level checks for sensitive operations
- [ ] Implement API modules:
  - Auth API
  - Booking API
  - Payment API (initiate/confirm)
  - Refund API
  - Admin API (read-only operational endpoints)
- [ ] Add idempotency middleware/filter for payment and refund endpoints.
- [ ] Implement audit event pipeline with required fields from `guardrails.md`.
- [ ] Integrate payment gateway abstraction:
  - provider interface + implementation
  - webhook endpoint with signature verification and replay protection
- [ ] Add global exception handling (`@ControllerAdvice`) with consistent error schema.
- [ ] Add observability:
  - correlation/request IDs
  - structured logs
  - actuator health/readiness
  - metrics for payment success/failure, webhook latency, reconciliation lag
- [ ] Add containerization support:
  - create `backend/Dockerfile` (multi-stage build),
  - add `backend/.dockerignore`,
  - provide compose setup for backend + database,
  - define docker profile/env variables for local container runs.
- [ ] Add tests:
  - unit tests for services
  - integration tests for APIs and DB interactions
  - security tests for authz/authn failures
  - negative tests for invalid input and idempotency behavior

## API Minimum Endpoints
- `POST /api/v1/auth/login`
- `GET /api/v1/bookings`
- `POST /api/v1/bookings`
- `POST /api/v1/payments`
- `POST /api/v1/payments/{paymentId}/confirm`
- `POST /api/v1/refunds`
- `POST /api/v1/payments/webhook`
- `GET /api/v1/admin/reconciliation/status`

## Data and Money Rules
- Use `BigDecimal` for all money fields.
- Store currency as ISO 4217 code.
- Never mutate historical ledger entries; use compensating entries.
- Server computes payable amount (never trust client totals).

## Security Gates (Must Pass)
- [ ] No hardcoded secrets.
- [ ] All non-public endpoints protected.
- [ ] Input validation on all write endpoints.
- [ ] Webhook signature verification enabled.
- [ ] Sensitive data masked in logs.
- [ ] Dependency scan has no unresolved Critical/High findings.

## Suggested Scaffold Commands (PowerShell)
```powershell
# From workspace root
# Verify Java and Maven first
java -version
mvn -version

# If backend app is not generated yet, generate with Spring Initializr or IDE wizard,
# then place resulting project in backend/
```

## Test and Verify Commands (PowerShell)
```powershell
# Run backend tests
Set-Location "backend"
mvn clean test

# Run app locally
mvn spring-boot:run
```

## Docker Commands (PowerShell)
```powershell
# Build backend image
Set-Location "backend"
docker build -t booking-backend:local .

# Run backend + postgres via compose
docker compose -f docker-compose.backend.yml up --build
```

## Definition of Done
- [ ] APIs are implemented and documented via OpenAPI.
- [ ] All required tests pass in CI.
- [ ] Audit logging is present for booking/payment/refund/admin actions.
- [ ] Payment flow supports idempotency and webhook signature validation.
- [ ] CVE/security gates pass per `.copilot/guardrails.md` and `.copilot/coding-guardrails.md`.
- [ ] `backend/README.md` updated with setup, env vars, and run/test instructions.
