# Coding Guardrails

This document defines required coding standards for backend and frontend development.
These controls are mandatory for all pull requests.

## 1) Universal Engineering Standards
- Follow clean code principles: readable naming, small functions, single responsibility.
- No dead code, commented-out blocks, or TODOs without tracked issue IDs.
- All changes require tests proportional to risk.
- Code review is mandatory; no direct commits to protected branches.
- Use semantic versioning and changelog updates for user-facing changes.
- Do not merge if lint, formatting, unit tests, integration tests, or security checks fail.

## 2) Java Standards
- Use Java LTS versions only (project standard runtime).
- Enforce style with Checkstyle/Spotless (or equivalent) in CI.
- Use `final` where practical for immutability and intent clarity.
- Prefer constructor injection; avoid field injection.
- Avoid `null` where possible; use Optional for return values (not for fields).
- Never swallow exceptions; log with context and rethrow or map to domain errors.
- Use parameterized logging; never build log strings with sensitive values.
- Use `BigDecimal` for monetary values; never use floating-point for money.
- Enforce input validation at boundaries using Bean Validation (`@Valid`, constraints).

## 3) Spring Boot Standards
- Use layered architecture (`controller`, `service`, `repository`) with clear boundaries.
- Keep controllers thin; business logic belongs in services.
- Externalize configuration; no secrets in `application*.yml` committed to git.
- Enforce security with Spring Security on all non-public endpoints.
- Use method-level authorization (`@PreAuthorize`) for sensitive operations.
- Validate and sanitize request payloads before processing.
- Global exception handling must be centralized (`@ControllerAdvice`).
- Return consistent error responses with trace/correlation IDs.
- Use transactions explicitly for financial operations (`@Transactional`).
- Prevent N+1 queries and unbounded fetches; paginate list endpoints.
- Use migration tooling (Flyway/Liquibase); no manual production schema drift.

## 4) API Design Standards
- Version APIs (for example: `/api/v1`).
- Follow REST conventions and consistent naming.
- Use idempotency keys for create/payment/refund operations.
- Do not expose internal stack traces or framework exception messages.
- Define explicit request/response contracts and validation rules.
- Enforce rate limits and anti-abuse controls on auth and payment endpoints.

## 5) JavaScript and TypeScript Standards
- Use strict mode and strict TypeScript settings where applicable.
- Prefer `const` over `let`; avoid `var`.
- Avoid `any`; use precise types and runtime validation for untrusted inputs.
- Keep functions pure where practical; isolate side effects.
- Never use `eval`, `new Function`, or dynamic script execution.
- Use ESLint and Prettier in CI with zero-warning policy for security rules.
- Manage dependencies with lockfiles; do not commit with unresolved audit blockers.

## 6) Angular Standards
- Use Angular latest stable major approved by project baseline.
- Organize by feature modules/domains, not only by technical type.
- Use OnPush change detection where practical for performance predictability.
- Use typed reactive forms for user input and validation.
- Keep components presentational when possible; move logic to services.
- Use route guards for authorization-sensitive routes.
- Use Angular `HttpInterceptor` for auth headers, correlation IDs, and error mapping.
- Centralize API models and mappers; do not couple UI directly to raw API payloads.
- Avoid bypassing Angular sanitization APIs except in approved, reviewed cases.

## 7) Frontend Security and XSS Guardrails
- Treat all user-controlled content as untrusted.
- Do not use `innerHTML` with unsanitized input.
- Do not use `bypassSecurityTrustHtml`, `bypassSecurityTrustScript`, `bypassSecurityTrustUrl`, or similar bypass APIs without security approval.
- Render user content as text by default, not HTML.
- Sanitize rich text with a vetted sanitizer before rendering.
- Enforce strong Content Security Policy (CSP):
  - no `unsafe-inline` for scripts,
  - no `unsafe-eval`,
  - script/style sources allowlisted.
- Set secure headers at gateway/server:
  - `Content-Security-Policy`
  - `X-Content-Type-Options: nosniff`
  - `Referrer-Policy`
  - `Permissions-Policy`
  - `X-Frame-Options` or CSP `frame-ancestors`
- Protect against CSRF for cookie-based auth with anti-CSRF tokens and same-site cookies.
- Escape output contextually (HTML, URL, JS, CSS) when templating outside Angular protections.

## 8) Authentication, Authorization, and Session Rules
- Use proven auth protocols (OAuth2/OIDC) and short-lived tokens.
- Store tokens securely; avoid localStorage for high-risk session tokens when possible.
- Enforce MFA for admin and support roles.
- Implement least privilege and deny-by-default authorization.
- Re-check authorization server-side for every sensitive operation.

## 8.1) Native Bridge (WebView) Standards
- Bridge integration must be isolated in a dedicated adapter/service layer.
- Define and validate strict typed message envelopes for all bridge traffic.
- Allow only approved bridge event types; reject unknown events by default.
- Implement timeout, retry, and fallback behavior when native bridge is unavailable.
- Never execute script/code from bridge payloads.
- Never pass secrets, long-lived tokens, or sensitive PII through bridge logs.
- Sanitize deep link/navigation targets received through bridge events.
- Maintain backward-compatible bridge contract versioning; fail safely on mismatch.

## 9) Logging and Sensitive Data Handling
- Never log secrets, passwords, tokens, card data, CVV, or full PII.
- Mask account identifiers and payment references in logs.
- Include correlation/request IDs in all logs.
- Use structured logging with consistent fields.
- Keep audit logs append-only and tamper-evident.

## 10) Dependency and CVE Standards
- Use only supported, non-EOL frameworks, libraries, and runtimes.
- Pin and lock dependency versions (`pom.xml`, lockfiles).
- Run dependency scanning in CI for backend and frontend.
- Block merge for unresolved critical or high vulnerabilities unless approved exception exists.
- Track approved exceptions with owner, expiry date, and mitigation notes.
- Patch SLAs:
  - Critical: within 24 hours
  - High: within 72 hours
  - Medium: within 14 days
  - Low: next scheduled release

## 11) Testing and Verification Standards
- Minimum test expectations per PR:
  - unit tests for new logic,
  - integration tests for API/data changes,
  - security regression tests for auth/payment/XSS-sensitive changes.
- Add negative tests for invalid inputs and authorization failures.
- Maintain API contract tests between frontend and backend.
- Run SAST and secret scanning in CI and block on policy failures.

## 12) Definition of Done (Coding)
A change is complete only when all conditions below are met:
- Code follows these guardrails and project style rules.
- Tests are added/updated and passing.
- Security checks pass (SAST, dependency, secrets, policy).
- Observability updated where needed (logs/metrics/traces).
- Documentation updated for behavior, API, or config changes.

## 13) Prohibited Patterns (Immediate Rejection)
- Hardcoded secrets/credentials in code, tests, scripts, or configs.
- Dynamic SQL string concatenation with untrusted inputs.
- Disabled auth/authorization checks in production paths.
- Manual HTML/script injection from unsanitized input.
- Ignoring security scanner findings without tracked exception.
- Money math with floating-point types.

