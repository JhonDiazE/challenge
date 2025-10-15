# Challenge 

## Requirements
- Java 21
- Maven
- Docker & Docker Compose

## Run with docker-compose (recommend)
1. Build jar:
   mvn clean package -DskipTests

2. Start containers:
   docker-compose up --build

API: http://localhost:8080

Swagger UI: http://localhost:8080/swagger-ui/index.html

Endpoints:
- POST /api/payment/process
- GET /api/payment/provider/{provider}
- GET /api/payment
## Config
- docker-compose sets DB host to `db` for containerized run.

## Tests
mvn test


