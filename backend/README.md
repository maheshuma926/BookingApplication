# Backend

## What Is Implemented
- Spring Boot backend with layered architecture (`controller -> service -> repository`)
- JWT login endpoint and secured APIs
- Booking, payment, refund, webhook, and admin reconciliation endpoints
- Validation, centralized error handling, correlation ID propagation, and audit event persistence
- Flyway migration for core tables
- Docker support for local containerized runs

## Default Local Credentials (dev profile)
- User: `user` / Password: `password`
- Admin: `admin` / Password: `admin123`

Use environment variables to override defaults in non-local environments.

## Key API Endpoints
- `POST /api/v1/auth/login`
- `GET /api/v1/bookings`
- `POST /api/v1/bookings`
- `POST /api/v1/payments`
- `POST /api/v1/payments/{paymentId}/confirm`
- `POST /api/v1/payments/webhook`
- `POST /api/v1/refunds`
- `GET /api/v1/admin/reconciliation/status`

## Required Environment Variables
- `APP_JWT_SECRET` (required outside local dev)
- `APP_PAYMENT_WEBHOOK_SECRET`
- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`

## Local Run (without Docker)
```powershell
Set-Location "backend"
mvn clean test
mvn spring-boot:run
```

## H2 Console (dev profile)
Open `http://localhost:8080/h2-console` and use:
- JDBC URL: `jdbc:h2:file:./data/bookingdb;MODE=PostgreSQL;DB_CLOSE_ON_EXIT=FALSE`
- User Name: `sa`
- Password: *(leave empty)*

Important: run the backend first. File-based DB data is persisted under `backend/data/`.

## Docker Support
Files added for containerization:
- `Dockerfile`
- `.dockerignore`
- `docker-compose.backend.yml`

### Build backend Docker image
```powershell
Set-Location "backend"
docker build -t booking-backend:local .
```

### Run backend + PostgreSQL with Docker Compose
```powershell
Set-Location "backend"
docker compose -f docker-compose.backend.yml up --build
```

### Stop compose stack
```powershell
Set-Location "backend"
docker compose -f docker-compose.backend.yml down
```

## Notes
- Compose file uses sample local DB credentials for development only.
- Do not use local sample credentials in staging/production.
- Configure production secrets using environment variables or a secrets manager.
