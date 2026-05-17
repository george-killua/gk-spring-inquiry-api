# GK Spring Inquiry API

Small Spring Boot REST API by **GK Coding**.

This project demonstrates a clean backend foundation for project inquiry/contact flows: validation, REST endpoints, health checks, and test coverage.

## Features

- Spring Boot REST API
- Request validation
- Project inquiry creation
- Health endpoint
- In-memory storage for demo simplicity
- MockMvc tests

## Endpoints

```http
GET /api/health
POST /api/inquiries
GET /api/inquiries
```

Example request:

```json
{
  "name": "George",
  "email": "info@gkcoding.dev",
  "phone": "+436642623132",
  "service": "Android app",
  "message": "Build a clean app demo"
}
```

## Run

```bash
./gradlew bootRun
```

## Test

```bash
./gradlew test
```

## Purpose

This is a portfolio/demo project. It is intentionally small, focused, and easy to extend with persistence, email delivery, authentication, and rate limiting.
