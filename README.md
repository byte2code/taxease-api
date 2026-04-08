# TaxEase API

Spring Boot REST API for managing tax filing records with MySQL persistence, HTTP Basic security, and method-level role-based authorization.

## Overview

This project demonstrates a compact Spring Boot API for tax-record management. It focuses on secure access to filing records, CRUD-style workflows, user-based record lookup, and approval-state updates in a layered architecture. This version refines the security design by moving access control to method-level authorization with Spring Security annotations.

## Concepts and Features Covered

- Spring Boot REST API setup
- Spring Data JPA repository pattern
- MySQL-backed persistence
- Spring Security HTTP Basic authentication
- In-memory authenticated users with role-based authorization
- Method-level security using `@EnableMethodSecurity`
- Endpoint protection using `@PreAuthorize`
- DTO-based record creation and update flow
- `GET` endpoint for retrieving a tax record by ID
- `GET` endpoint for listing all tax records
- `POST` endpoint for creating a tax record
- `PUT` endpoint for updating a tax record
- `DELETE` endpoint for deleting a tax record
- Derived query for retrieving tax records by username
- Approval and rejection endpoints protected for admin-only access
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
5. Use HTTP Basic authentication with one of the configured users:
   Username: `john`
   Password: `john123`
   Role: `NORMAL`

   Username: `steve`
   Password: `abc123`
   Role: `ADMIN`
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

Access notes:

- `@PreAuthorize("hasRole('NORMAL')")` protects record listing and creation for normal users
- `@PreAuthorize("hasRole('ADMIN')")` protects approve and reject actions for admins
- method-level annotations now define access rules instead of URL matcher rules in the security config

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

- Demonstrates method-level authorization with Spring Security annotations
- Shows how endpoint access rules can move from configuration into controller methods
- Uses DTO-to-entity conversion inside a service-layer workflow
- Includes explicit approval and rejection flows to model state changes on domain records
- Connects a CRUD API to a MySQL-backed persistence layer with role-based protection

## GitHub Metadata

- Suggested repository description: `Spring Boot REST API for managing tax filing records with MySQL persistence, HTTP Basic security, and method-level role-based authorization.`
- Suggested topics: `java`, `java-17`, `spring-boot`, `spring-security`, `spring-data-jpa`, `mysql`, `rest-api`, `tax-management`, `basic-auth`, `method-security`, `maven`, `learning-project`, `portfolio-project`
