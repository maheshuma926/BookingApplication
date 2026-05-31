# TestRequests

This folder contains HTTP client request files to test backend endpoints.

## Files
- `backend-endpoints.http`: covers login, bookings, payments, webhook, refunds, and admin reconciliation.

## Usage
- Open `backend-endpoints.http` in IntelliJ IDEA.
- Start backend locally.
- Run requests top-to-bottom so dynamic variables (`userToken`, `bookingId`, `paymentId`, `adminToken`) are populated.

## Notes
- Webhook signature in `backend-endpoints.http` matches payload `payment_webhook_event_ok` and default local secret `local-webhook-secret`.
- If you change payload or secret, regenerate signature.

