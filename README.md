# FX Deals Import API

This project is a Spring Boot REST API that imports and stores Foreign Exchange (FX) deals into a PostgreSQL database.

It supports:
- Single deal creation
- Bulk deal import
- Duplicate detection (no duplicates allowed)
- Partial success (no rollback when one row fails)

---

## Technologies Used

- Java 21
- Spring Boot
- PostgreSQL (Docker)
- JPA / Hibernate
- Playwright (API Testing)
- JUnit + Mockito (Unit Tests)

---

## How To Run The Project (local)

### 1. Start PostgreSQL using Docker

Run this command:

```bash
docker-compose up -d db
```
Make sure the container db is running.

### 2. Run the Spring Boot application
Run this command:

```bash
./mvnw spring-boot:run
```

The application will start at:

http://localhost:8080

## How To Run The Project with Docker
You can run both the database and the application using Docker
```bash
docker-compose up -d --build
```
When running with Docker, the API will be available at:

http://localhost:8080

## API Endpoints
### Import multiple deals

POST

http://localhost:8080/api/deals/import


Sample JSON body:
```
[
{
"dealUniqueId": "FX-1005",
"fromCurrencyIsoCode": "USD",
"toCurrencyIsoCode": "EUR",
"dealTimestamp": "2024-01-01T12:00:00",
"dealAmount": 1000
}
]
```
## Running Tests
### Run unit + integration tests

```bash
./mvnw test
```
### Run Playwright API tests

```bash
npx playwright test
```

## Performance Testing (k6)

A simple load test is available using k6, under `k6/fx_deals_load_test.js`.

To run it:

```bash
k6 run k6/fx_deals_load_test.js
```
## Postman Collection

A Postman collection is included in this project to test all API endpoints.

## Makefile

A Makefile is included to simplify running common commands.

Examples:
```bash
make build
make test
make docker-up
make docker-down
```
## Logging & Error Handling

Input validation is applied before saving data.

Duplicate deals are skipped.

Errors are logged without stopping the import process.


## Author
Built by: Ikram EL HASSANI
