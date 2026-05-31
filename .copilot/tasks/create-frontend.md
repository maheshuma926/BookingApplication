# Task: Create Frontend

## Goal
Build a secure, maintainable Angular frontend for Booking App that supports booking and payment flows with strong UX, validation, and frontend security controls.

## Scope
- In scope:
  - Angular app scaffold and feature architecture
  - Auth UI flow and protected routes
  - Booking, checkout, payment status, and refund request screens
  - API integration with typed clients
  - Frontend security controls (XSS/CSRF/CSP-safe patterns)
  - Unit and E2E tests
- Out of scope (for this task):
  - Backend business logic
  - Native mobile apps

## Stack Source of Truth
Use `.copilot/tech-stack.md` as the authoritative source for:
- Angular version,
- TypeScript compatibility,
- package manager and lockfile policy,
- styling/testing tooling,
- security/compliance tooling in CI.

Do not redefine or hardcode conflicting versions in this task file.

## Native Bridge Source of Truth
Use `.copilot/native-bridge-contract.md` as the authoritative contract for WebView/native communication.

## Implementation Checklist
- [ ] Scaffold Angular app under `frontend/` with strict mode enabled.
- [ ] Create folder structure by feature/domain:
  - `core` (interceptors, guards, config)
  - `shared` (reusable UI components/pipes)
  - `features/auth`
  - `features/bookings`
  - `features/payments`
  - `features/refunds`
  - `features/admin` (if required)
- [ ] Configure environment files for API base URLs (no secrets in frontend config).
- [ ] Implement app shell:
  - top navigation
  - route layout
  - error and not-found pages
- [ ] Implement authentication flow:
  - login form with validation
  - token/session handling policy aligned to backend
  - route guards for protected pages
- [ ] Implement booking flow:
  - booking list + details
  - create/edit booking forms (reactive forms)
  - server-side validation message mapping
- [ ] Implement payment flow:
  - checkout screen
  - payment initiation and status polling/refresh
  - confirmation/failure states
- [ ] Integrate payment widget/hosted fields (if provider requires frontend embed).
- [ ] Implement refund request flow and status tracking screen.
- [ ] Add HTTP interceptors:
  - auth header injection
  - correlation ID header
  - centralized API error mapping
- [ ] Add loading, retry, and empty/error UX states for all API-driven views.
- [ ] Add accessibility baseline:
  - keyboard navigation
  - semantic labels
  - sufficient contrast
- [ ] Implement native bridge adapter service for WebView mode:
  - runtime bridge detection (`window.AndroidBridge`),
  - typed request/response envelope validation,
  - timeout and retry handling,
  - safe fallback to browser mode when bridge is unavailable.
- [ ] Add bridge events needed for app integration:
  - `BRIDGE_READY`,
  - app context request/response,
  - auth token request/response,
  - payment result notify,
  - deep link notify.

## Frontend Security and XSS Checklist
- [ ] Do not render untrusted HTML directly.
- [ ] Avoid unsafe DOM APIs (`innerHTML`) unless content is sanitized and approved.
- [ ] Do not use Angular sanitization bypass APIs without explicit security sign-off.
- [ ] Encode/escape user-derived data based on output context.
- [ ] Ensure auth/session flow is protected against CSRF if cookies are used.
- [ ] Validate and sanitize all user input before submission.
- [ ] Ensure error messages do not leak stack traces or sensitive metadata.
- [ ] Validate and allowlist all native bridge event types and payloads.
- [ ] Never execute dynamic code from native bridge messages.

## API Integration Rules
- Use typed request/response interfaces for all endpoints.
- Keep API clients in one layer (service adapters), not inside components.
- Add contract checks for critical payloads (booking/payment/refund).
- Map backend error codes to user-friendly messages.

## Suggested Scaffold Commands (PowerShell)
```powershell
# From workspace root
# Verify Node and npm first
node -v
npm -v

# If frontend app is not generated yet, scaffold Angular project into frontend/
# using Angular CLI with strict mode and routing enabled
```

## Test and Verify Commands (PowerShell)
```powershell
# Install dependencies
Set-Location "frontend"
npm install

# Run unit tests
npm test

# Run app locally
npm start

# Run E2E tests (if configured)
npx playwright test
```

## Definition of Done
- [ ] Core booking and payment user journeys are implemented and manually smoke-tested.
- [ ] Route guards and auth checks protect restricted pages.
- [ ] XSS and frontend security checklist items are satisfied.
- [ ] Unit tests and E2E tests pass in CI.
- [ ] Dependency scanning has no unresolved Critical/High findings.
- [ ] `frontend/README.md` updated with setup, env config, and run/test instructions.
