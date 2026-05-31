# How To Use All Markdown Files With Prompts (Step-by-Step)

This guide explains how to use the project Markdown files as a prompt-driven workflow to build the app safely and consistently.

## 1) Files and Their Purpose
- `README.md` -> top-level AI code rules and completion checklist.
- `plan.md` -> end-to-end execution plan by phases.
- `.copilot/system.md` -> system blueprint and mandatory engineering directives.
- `.copilot/business-requirements.md` -> business scope, workflows, and acceptance criteria.
- `.copilot/tech-stack.md` -> stack/version source of truth.
- `.copilot/guardrails.md` -> security, auditability, CVE, and release controls.
- `.copilot/coding-guardrails.md` -> coding standards and secure coding practices.
- `.copilot/native-bridge-contract.md` -> WebView <-> Android native bridge contract.
- `.copilot/tasks/create-backend.md` -> backend implementation checklist.
- `.copilot/tasks/create-frontend.md` -> frontend implementation checklist.
- `.copilot/tasks/integrate.md` -> integration and release-readiness checklist.

## 2) Recommended Prompt Sequence
Use prompts in this order for each delivery cycle:
1. Planning
2. Backend build
3. Frontend build
4. Integration
5. Security hardening and release

## 3) Step-by-Step Prompt Templates

### Step 1: Planning Prompt
Use when starting work.

```text
Read `README.md`, `plan.md`, `.copilot/system.md`, `.copilot/business-requirements.md`, `.copilot/tech-stack.md`, `.copilot/guardrails.md`, and `.copilot/coding-guardrails.md`.
Create an execution checklist for Phase 0 and Phase 1 from `plan.md`.
Do not deviate from stack or guardrails.
```

### Step 2: Backend Prompt
Use to implement backend features.

```text
Follow `README.md`, `.copilot/tech-stack.md`, `.copilot/guardrails.md`, `.copilot/coding-guardrails.md`, and `.copilot/tasks/create-backend.md` strictly.
Implement next unchecked backend items only.
Use clean architecture (controller -> service -> repository), add validation, logging, error handling, tests, and Docker support.
After coding, run backend tests and report results.
```

### Step 3: Frontend Prompt
Use to implement frontend features.

```text
Follow `README.md`, `.copilot/tech-stack.md`, `.copilot/guardrails.md`, `.copilot/coding-guardrails.md`, `.copilot/native-bridge-contract.md`, and `.copilot/tasks/create-frontend.md` strictly.
Implement next unchecked frontend items only.
Keep frontend/backend separate, enforce XSS-safe patterns, and implement native bridge adapter with browser fallback.
After coding, run frontend tests and report results.
```

### Step 4: Integration Prompt
Use after backend and frontend core features are ready.

```text
Follow `.copilot/tasks/integrate.md` strictly.
Integrate backend and frontend using versioned API contracts.
Validate auth, booking, payment, refund, webhook, and native bridge flows.
Run integration checks and list failed/passed checkpoints.
```

### Step 5: Security and Release Prompt
Use before release.

```text
Use `.copilot/guardrails.md` and `.copilot/coding-guardrails.md` as release gates.
Verify no unresolved Critical/High CVEs, audit events are complete, and observability checks are in place.
Produce a release readiness checklist with evidence and any blockers.
```

## 4) Prompting Rules (Always Include)
Include these lines in most implementation prompts:

```text
- Follow `.copilot/*.md` strictly.
- Do not deviate from the defined tech stack.
- Keep frontend and backend code separate.
- Add tests for changed behavior.
- Do not hardcode secrets.
```

## 5) Change Control Prompt (When Requirements Change)
Use when you want to modify behavior or scope.

```text
Update `.copilot/business-requirements.md` first with new/changed requirement and acceptance criteria.
Then update affected task files under `.copilot/tasks/`.
Then implement code changes aligned to updated docs.
Provide a short impact summary.
```

## 6) Bug Fix Prompt
Use for defects without changing scope.

```text
Read relevant task file and guardrails.
Fix only the reported bug with minimal change.
Add regression test(s).
Run tests and provide results.
Do not introduce stack or architecture changes.
```

## 7) Suggested Day-to-Day Workflow
1. Start with `plan.md` and pick next unchecked items.
2. Send the appropriate phase prompt template.
3. Implement only scoped items.
4. Run tests and security checks.
5. Update docs/checklists.
6. Move to next phase.

## 8) Completion Criteria
Work is complete only when:
- Required task checklist items are done.
- Tests pass.
- Security/CVE gates pass.
- Docs are updated.
- Integration checks pass.

## 9) Quick Prompt (Single Message)
Use this when you want a single prompt to continue progress safely:

```text
Follow `README.md`, `plan.md`, and all `.copilot/*.md` files strictly.
Continue with the next unchecked items in the current phase.
Do not deviate from stack or architecture.
Keep frontend/backend separate.
Add/update tests, run them, and report results.
Update relevant docs/checklists after implementation.
```

