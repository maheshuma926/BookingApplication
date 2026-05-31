# Native Bridge Contract (WebView <-> Android)

## 1) Purpose
Define a stable, secure contract so the frontend running inside Android WebView can communicate with the native app.

## 2) Design Principles
- Frontend works in both browser and WebView modes.
- Bridge calls are versioned and strongly typed.
- Unknown/invalid messages are rejected safely.
- No sensitive secrets are sent through bridge payloads.

## 3) Runtime Detection
Frontend should detect bridge availability at runtime.
Expected bridge object (Android side):
- `window.AndroidBridge` (preferred)

If unavailable, frontend must continue in browser mode with graceful fallbacks.

## 4) Message Envelope (Required)
All bridge messages must use this envelope:
- `version`: string (example `1.0`)
- `requestId`: string UUID
- `type`: string event/action name
- `timestamp`: ISO-8601 UTC
- `payload`: object

Example request:
```json
{
  "version": "1.0",
  "requestId": "c2cb6eaf-6f46-44ae-a0e7-866b3c86713f",
  "type": "AUTH_TOKEN_REQUEST",
  "timestamp": "2026-05-31T12:00:00Z",
  "payload": {}
}
```

Example response:
```json
{
  "version": "1.0",
  "requestId": "c2cb6eaf-6f46-44ae-a0e7-866b3c86713f",
  "type": "AUTH_TOKEN_RESPONSE",
  "timestamp": "2026-05-31T12:00:00Z",
  "payload": {
    "success": true,
    "token": "<redacted>"
  }
}
```

## 5) Initial Event Types (v1)
- `BRIDGE_READY` -> frontend announces it is ready.
- `APP_CONTEXT_REQUEST` / `APP_CONTEXT_RESPONSE` -> locale, app version, device metadata (non-sensitive).
- `AUTH_TOKEN_REQUEST` / `AUTH_TOKEN_RESPONSE` -> fetch short-lived token from native layer.
- `PAYMENT_RESULT_NOTIFY` -> native notifies web layer of payment completion status.
- `DEEP_LINK_NOTIFY` -> native sends target route info.
- `LOG_EVENT` -> frontend sends structured operational event to native logger (non-sensitive only).

## 6) Frontend API Surface (suggested)
Frontend wrapper service methods:
- `isNativeBridgeAvailable(): boolean`
- `send<TRequest, TResponse>(type, payload): Promise<TResponse>`
- `on(type, handler): unsubscribe`

Bridge implementation must:
- enforce envelope validation,
- enforce timeout/retry behavior,
- map bridge errors to safe UI errors.

## 7) Security Requirements
- Validate every inbound/outbound message against schema.
- Reject unsupported `version` or unknown `type`.
- Never pass credentials/secrets in logs.
- Sanitize route/deep link targets before navigation.
- Apply strict allowlist for accepted bridge event types.
- Do not execute dynamic code from bridge payloads.

## 8) Error Contract
Use normalized error payload:
- `code`: string
- `message`: safe user/dev message
- `requestId`: originating request ID
- `retryable`: boolean

## 9) Versioning Rules
- Contract is backward compatible within major version.
- Breaking changes require major version bump (for example `2.0`).
- Frontend must fail safely when native bridge version is unsupported.

## 10) Test Requirements
- Unit tests for envelope validation and type guards.
- Browser-mode tests (no bridge object present).
- WebView-mode tests with mocked bridge object.
- Negative tests for malformed payloads, unknown events, timeout/retry.

## 11) Observability
- Include `requestId` correlation in bridge logs.
- Capture bridge latency and failure metrics.
- Surface bridge health status for diagnostics screen.

