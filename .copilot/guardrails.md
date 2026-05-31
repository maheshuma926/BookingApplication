# Booking App Guardrails

## 1) Non-Negotiable Security Baseline
- Enforce TLS 1.2+ everywhere; reject plain HTTP outside local development.
- Apply least privilege for users, services, databases, queues, and CI/CD identities.
- Use separate environments (`dev`, `staging`, `prod`) with isolated credentials and data.
- Never store secrets in code, logs, or client-side bundles; use a secrets manager with rotation.
- Block release if any critical control in this document fails.

## 2) Auditability and Evidence
- Every business-critical action must emit structured, immutable audit events.
- Audit event minimum fields:
  - `event_id` (UUID)
  - `event_time` (UTC ISO-8601)
  - `actor_type` (`user`, `service`, `admin`)
  - `actor_id`
  - `action`
  - `resource_type`
  - `resource_id`
  - `request_id` / `correlation_id`
  - `outcome` (`success`, `failure`)
  - `reason_code` (when failed/denied)
  - `ip_hash` and `user_agent_hash` (no raw sensitive data)
- Store audit logs in append-only storage with retention and legal hold support.
- Time synchronization (NTP) is mandatory for all nodes to keep audit timelines valid.
- Prohibit manual audit log deletion; break-glass access must be separately audited.

## 3) Financial Transaction Guardrails
- Use ledger-style bookkeeping:
  - Double-entry model (`debit`, `credit`) for money movement.
  - No destructive updates; corrections are compensating entries.
- Enforce idempotency for all payment initiation and refund endpoints.
- Transaction states must be explicit and finite (e.g., `INITIATED`, `AUTHORIZED`, `CAPTURED`, `FAILED`, `REFUNDED`, `CHARGEBACK`).
- Never trust client-calculated totals; compute final payable amount on server side.
- All money values use fixed-precision decimal and explicit currency code (`ISO 4217`).
- Daily automated reconciliation required between internal ledger and payment gateway settlement reports.
- Any mismatch must create an incident and an auditable exception record.

## 4) Payment Gateway Security
- Prefer hosted fields/tokenized flows so card data never touches app servers.
- PCI DSS scope minimization is required; do not store PAN/CVV.
- Verify webhook signatures, timestamps, and replay protection on every callback.
- Use allowlists (source IP/ranges where feasible) plus signature verification.
- Require Strong Customer Authentication where legally required (e.g., PSD2 SCA regions).
- Capture gateway request/response metadata safely (no sensitive payload leakage).

## 5) API and Data Protection
- All sensitive endpoints require authentication and authorization checks.
- Use RBAC/ABAC for admin and financial operations.
- Enforce input validation at API boundary; reject unknown/unsafe fields.
- Add rate limits and abuse detection for login, checkout, payment, and refund APIs.
- Encrypt sensitive data at rest; protect keys with KMS/HSM-backed key management.
- Mask/redact PII and payment-related metadata in logs, traces, and error messages.

## 6) Dependency, API Versioning, and CVE Policy
- Use only supported, non-EOL runtime/framework versions.
- Pin direct dependencies and lock transitive dependency versions via lockfiles.
- Maintain an SBOM (Software Bill of Materials) per release artifact.
- Run SAST, dependency scanning, secret scanning, and IaC scanning in CI.
- CVE remediation SLAs:
  - Critical: patch/mitigate within 24 hours.
  - High: within 72 hours.
  - Medium: within 14 days.
  - Low: within 30 days or next planned release.
- Block production release when unresolved Critical/High CVEs affect reachable runtime paths.
- Enforce signed artifacts and provenance attestations in CI/CD.
- API versioning rules:
  - Public APIs must be versioned (e.g., `/api/v1`).
  - Breaking changes require new version and migration notes.
  - Deprecations require notice period and sunset date.
- Dependency freshness policy:
  - Automated update PRs at least weekly.
  - Security updates can bypass feature freeze under emergency change control.

## 7) Observability, Monitoring, and Alerting
- Define SLOs for payment success rate, latency, webhook processing, and reconciliation lag.
- Alert on:
  - failed payment spikes,
  - refund anomalies,
  - ledger imbalance,
  - auth failures,
  - CVE gate failures,
  - disabled audit pipeline.
- Retain operational logs/metrics/traces per compliance and forensic needs.
- Keep runbooks for payment failure handling, rollback, and gateway outage modes.

## 8) Data Governance and Privacy
- Data classification required (`public`, `internal`, `confidential`, `restricted`).
- Collect minimum required PII; enforce purpose limitation.
- Support data subject workflows where applicable (access, deletion, correction).
- Define retention schedule for bookings, payments, and audit records by policy/legal basis.
- Use pseudonymization/anonymization for analytics and lower environments.

## 9) Access Control and Operational Safety
- Enforce MFA for admin and production access.
- Separate duties: developers cannot approve their own production releases.
- Use just-in-time privileged access with automatic expiry.
- Break-glass procedure must require incident ticket and post-incident review.
- Protect admin APIs with additional controls (network restrictions and step-up auth).

## 10) SDLC and Release Gates
- Required before merge:
  - unit/integration tests pass,
  - security scans pass policy thresholds,
  - code review approval,
  - migration rollback plan when schema changes exist.
- Required before production deploy:
  - changelog and risk assessment,
  - successful staging verification,
  - CVE policy pass,
  - audit logging verification for new features.
- Post-deploy:
  - smoke tests,
  - payment flow canary,
  - reconciliation and error-rate checks.

## 11) Minimal Compliance Targets (Adapt to Jurisdiction)
- PCI DSS for payment handling scope.
- GDPR/UK GDPR or applicable privacy regime for personal data.
- SOC 2-aligned controls for security, availability, and change management.
- Local financial regulations for payment processing, refunds, and chargebacks.

## 12) Documentation That Must Exist
- Threat model for booking + payment flows.
- Data flow diagram with trust boundaries.
- Incident response plan and contact matrix.
- Key rotation and secret management SOP.
- Reconciliation SOP and monthly evidence archive.
- API version lifecycle and deprecation policy.

## 13) Enforced "No-Go" Conditions
- Any unresolved Critical CVE in production dependency graph.
- Missing or broken audit trail for financial actions.
- Unverified payment webhooks.
- Ability to mutate ledger history without compensating entries.
- Production secrets exposed in code, logs, or tickets.

## 14) Current Version Governance (Living Requirement)
- Maintain a version inventory file for backend and frontend dependencies and runtimes.
- For each release, record:
  - runtime versions,
  - framework versions,
  - payment SDK versions,
  - gateway API version/date,
  - scan results and exceptions.
- Require automated checks that fail when dependencies become EOL or vulnerable beyond SLA.
- Review version inventory at least monthly with a signed-off security checklist.

