# Tech Stack (Spring Boot + Angular)

This document defines the target technology baseline for the Booking App.
Use the latest stable releases at implementation time, with security and compatibility checks in CI.

## 1) Backend (Java + Spring)
- Language: Java 21 LTS (default target).
- Framework: Spring Boot latest stable (target the newest `3.x` stable release available at build time).
- Build Tool: Maven (primary) with optional Gradle support.
- Key Spring Modules:
  - Spring Web
  - Spring Security
  - Spring Validation
  - Spring Data JPA
  - Spring Actuator
- API Docs: springdoc-openapi (latest compatible with selected Spring Boot version).
- Database: PostgreSQL (latest stable minor approved by ops).
- DB Migrations: Flyway (preferred) or Liquibase.
- Testing:
  - JUnit 5
  - Spring Boot Test
  - Testcontainers (PostgreSQL)
  - Mockito
- Observability:
  - Micrometer
  - OpenTelemetry instrumentation
  - Prometheus-compatible metrics export

## 2) Frontend (Angular)
- Framework: Angular latest stable major (target newest stable available at scaffold time).
- Language: TypeScript latest version compatible with chosen Angular release.
- Package Manager: npm with lockfile committed.
- UI Strategy:
  - Angular standalone components (preferred)
  - Angular Router
  - Reactive Forms
  - Angular HttpClient + interceptors
- State Strategy:
  - Start with service-based state + RxJS signals/observables.
  - Introduce NgRx only if complexity justifies it.
- Styling:
  - SCSS
  - Design system tokens and reusable shared components
- Testing:
  - Unit tests (Jasmine/Karma or Jest based on workspace choice)
  - E2E tests with Playwright (preferred)

## 2.1) WebView and Native Bridge (Android Readiness)
- Frontend must run in both browser and Android WebView contexts.
- Native integration uses a versioned bridge contract documented in `.copilot/native-bridge-contract.md`.
- Bridge access is encapsulated in a typed frontend adapter/service (no direct bridge calls from components).
- Browser mode must remain fully functional when native bridge is unavailable.
- Test strategy must include mocked bridge tests for handshake, token exchange, and callback handling.

## 3) Security and Compliance Tooling
- SAST: CodeQL/Semgrep/Sonar (at least one required in CI).
- Dependency Scanning:
  - Backend: OWASP Dependency-Check or Snyk equivalent
  - Frontend: `npm audit` plus enterprise scanner
- Secret Scanning: Git hooks + CI scanner.
- SBOM: Generate per release (CycloneDX or SPDX format).

## 4) API and Integration
- API Style: REST (versioned routes, for example `/api/v1`).
- Auth: OAuth2/OIDC compatible token flow.
- Payments: Gateway SDK/API versions pinned and tracked per release.
- Contract Standard: OpenAPI spec generated from backend and consumed by frontend.

## 5) Version Governance (Mandatory)
- Always pin direct dependencies and commit lockfiles.
- Auto-create weekly dependency update PRs.
- Block release on unresolved Critical/High CVEs.
- Keep runtime/framework versions on supported, non-EOL tracks.
- Maintain release inventory of:
  - Java runtime version
  - Spring Boot version
  - Angular version
  - TypeScript version
  - Payment SDK/API versions

## 6) Recommended Initial Baseline (Validate Before Scaffolding)
Use these as starting targets, then confirm latest stable at implementation time:
- Java: `21`
- Spring Boot: latest stable `3.x`
- Angular: latest stable major at setup time
- Node.js: latest active LTS compatible with Angular target
- PostgreSQL: latest stable minor approved for deployment platform

## 7) Selection Rules for "Latest"
When multiple versions exist, choose in this order:
1. Latest stable non-RC/non-beta release.
2. Compatible with security tooling and production platform.
3. Supported by ecosystem dependencies (payment SDK, test libs, observability stack).
4. Lowest risk upgrade path for next quarter.

## 8) Out of Scope for Initial MVP
- Microservices decomposition (start with modular monolith).
- Multiple frontend frameworks.
- Non-relational primary database.

