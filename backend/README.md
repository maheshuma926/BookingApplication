# Backend

## Local Run (without Docker)
```powershell
Set-Location "backend"
mvn clean test
mvn spring-boot:run
```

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

