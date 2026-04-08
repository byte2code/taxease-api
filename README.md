# TaxEase API

Spring Boot REST API for managing tax filing records with MySQL persistence, form-login security, and layered controller-service-repository design.

## Overview

This project demonstrates a compact Spring Boot API for tax-record management. It focuses on secure access to filing records, simple CRUD-style workflows, user-based record lookup, and approval-state updates in a beginner-friendly layered architecture.

## Concepts and Features Covered

- Spring Boot REST API setup
- Spring Data JPA repository pattern
- MySQL-backed persistence
- Spring Security form-login configuration
- In-memory authenticated user setup
- DTO-based record creation and update flow
- `GET` endpoint for retrieving a tax record by ID
- `GET` endpoint for listing all tax records
- `POST` endpoint for creating a tax record
- `PUT` endpoint for updating a tax record
- `DELETE` endpoint for deleting a tax record
- Derived query for retrieving tax records by username
- Approval and rejection endpoints for filing status updates
- Custom exception handling for missing records

## Tech Stack

- Java 17
- Spring Boot 2.7
- Spring Web
- Spring Data JPA
- Spring Security
- MySQL
- Maven
- Lombok

## Project Structure

```text
TaxEase Template/
├── CHANGELOG.md
├── README.md
├── pom.xml
├── mvnw
├── mvnw.cmd
└── src/
    └── main/
        ├── java/com/CodingNinjas/TaxEase/
        │   ├── config/
        │   ├── controller/
        │   ├── dto/
        │   ├── exception/
        │   ├── model/
        │   ├── repository/
        │   ├── service/
        │   └── TaxEaseApplication.java
        └── resources/
            └── application.yml
```

## How to Run

1. Open a terminal in the project root.
2. Update the MySQL connection values in `src/main/resources/application.yml` if needed.
3. Run `mvn test`.
4. Run `mvn spring-boot:run`.
5. Sign in with the configured in-memory user:
   Username: `john`
   Password: `john123`
6. Use the API under `http://localhost:8080/api/tax`.

Available endpoints:

- `GET /api/tax/{id}`
- `GET /api/tax/all`
- `POST /api/tax`
- `PUT /api/tax/{id}`
- `DELETE /api/tax/{id}`
- `GET /api/tax?userName={userName}`
- `POST /api/tax/approve/{id}`
- `POST /api/tax/reject/{id}`

Example request body:

```json
{
  "userName": "john",
  "taxYear": "2024-2025",
  "income": 900000,
  "deductions": 150000
}
```

## Learning Highlights

- Demonstrates how to secure a Spring Boot REST API with Spring Security form login
- Shows DTO-to-entity conversion inside a service-layer workflow
- Uses a derived query to fetch records by username
- Includes explicit approval and rejection flows to model state changes on domain records
- Connects a simple CRUD API to a MySQL-backed persistence layer

## GitHub Metadata

- Suggested repository description: `Spring Boot REST API for managing tax filing records with MySQL persistence, Spring Security form login, and approval workflow endpoints.`
- Suggested topics: `java`, `java-17`, `spring-boot`, `spring-security`, `spring-data-jpa`, `mysql`, `rest-api`, `tax-management`, `maven`, `learning-project`, `portfolio-project`
