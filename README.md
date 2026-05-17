# GK Spring Inquiry API

![GK Spring Inquiry API preview](docs/preview.svg)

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

## Tech

`Java` · `Spring Boot` · `Bean Validation` · `MockMvc`

## Verify

```bash
./gradlew test
```

## Purpose

Portfolio/demo project. Intentionally small, focused, and easy to extend with persistence, email delivery, authentication, and rate limiting.
