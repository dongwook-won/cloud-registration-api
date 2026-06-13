# Cloud Course Registration API

Cloud-native university course registration REST API built with Spring Boot. Supports student management, section scheduling, enrollment validation, and tuition reporting. Deployed on **AWS ECS (Express Mode)** with **PostgreSQL on RDS**.

## Live Demo

| Resource | URL |
|----------|-----|
| Health | https://cl-b7f6411677ef4bc99f63bcef14b95083.ecs.us-east-1.on.aws/actuator/health |
| List students | https://cl-b7f6411677ef4bc99f63bcef14b95083.ecs.us-east-1.on.aws/api/students |
| Tuition report | https://cl-b7f6411677ef4bc99f63bcef14b95083.ecs.us-east-1.on.aws/api/reports/tuition |

## Architecture

```
Client (Browser / Postman)
        │
        ▼
AWS ECS Express Mode (Fargate + ALB)
        │  Spring Boot 3 / Java 17
        ▼
AWS RDS PostgreSQL
```

**AWS services used:** ECS Express Mode, ECR, RDS, VPC Security Groups, CloudWatch Logs

## Tech Stack

- Java 17, Spring Boot 3.5, Spring Data JPA
- PostgreSQL
- Docker, Docker Compose
- AWS ECS, ECR, RDS
- GitHub Actions (CI + ECR push)
- JUnit 5 integration tests

## API Endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | `/actuator/health` | Health check |
| POST | `/api/students` | Create student |
| GET | `/api/students` | List students |
| POST | `/api/sections` | Create section |
| GET | `/api/sections` | List sections |
| POST | `/api/sections/{id}/enrollments` | Enroll student |
| GET | `/api/reports/tuition` | Tuition report |

## Quick Start (Local)

### Prerequisites

- Java 17+
- Docker Desktop

### Run

```bash
docker compose up -d
./mvnw spring-boot:run
```

API: http://localhost:8080

### Run tests

```bash
./mvnw test
```

## Example Requests (curl)

Set base URL for local or production:

```bash
# Local
BASE=http://localhost:8080

# Production
BASE=https://cl-b7f6411677ef4bc99f63bcef14b95083.ecs.us-east-1.on.aws
```

### 1. Create student

```bash
curl -s -X POST "$BASE/api/students" \
  -H "Content-Type: application/json" \
  -d '{
    "studentType": "RESIDENT",
    "firstName": "John",
    "lastName": "Doe",
    "dateOfBirth": "2003-04-03",
    "major": "CS",
    "creditsCompleted": 60
  }'
```

### 2. Create section

```bash
curl -s -X POST "$BASE/api/sections" \
  -H "Content-Type: application/json" \
  -d '{
    "course": "CS100",
    "period": 1,
    "instructor": "PATEL",
    "classroom": "HIL114"
  }'
```

### 3. Enroll student (use IDs from previous responses)

```bash
curl -s -X POST "$BASE/api/sections/1/enrollments" \
  -H "Content-Type: application/json" \
  -d '{"studentId": 1}'
```

### 4. Tuition report

```bash
curl -s "$BASE/api/reports/tuition"
```

## Postman

Import `postman/cloud-registration-api.postman_collection.json`. The collection includes a `baseUrl` variable pre-set to the live deployment.

## Seed Demo Data (Live API)

```powershell
powershell -ExecutionPolicy Bypass -File scripts/seed-live-api.ps1
```

Or run the Postman collection requests in order: Health → Create Student → Create Section → Enroll → Tuition Report.

## Deployment

1. Build and push Docker image to **Amazon ECR**
2. Deploy container to **ECS Express Mode** (port `8080`, health path `/actuator/health`)
3. Connect to **RDS PostgreSQL** via environment variables:

| Variable | Description |
|----------|-------------|
| `SPRING_PROFILES_ACTIVE` | `prod` |
| `SPRING_DATASOURCE_URL` | JDBC URL to RDS |
| `SPRING_DATASOURCE_USERNAME` | DB username |
| `SPRING_DATASOURCE_PASSWORD` | DB password |

## CI/CD

On push to `main`, GitHub Actions runs `mvn test` and pushes the Docker image to ECR.

**Required GitHub Secrets:**

- `AWS_ACCESS_KEY_ID`
- `AWS_SECRET_ACCESS_KEY`

After a new image is pushed, update the ECS service to deploy the latest image.

## Project Origin

Business rules ported from a university Software Methodology course registration system (CLI), refactored into a production-style cloud REST API.

## Author

Dongwook Won — [GitHub](https://github.com/dongwook-won)
