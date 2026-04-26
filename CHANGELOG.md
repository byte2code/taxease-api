# Changelog

All notable changes to this project are documented in this file.

## [v6.0.0] - 2026-04-26

### Summary
Major TaxEase refresh that keeps the tax-record workflow intact while adding Google OAuth2 client registration alongside the existing Keycloak security configuration.

### Highlights

- Kept the Spring Boot 3.3 and Java 17 baseline.
- Preserved the user-linked tax filing flow and admin approval workflow.
- Continued the OAuth2/Keycloak security configuration and Thymeleaf login page.
- Added Google OAuth2 registration wiring in `application.yml`.
- Refreshed the tracked project tree from the new template snapshot.
- Rebuilt the README and changelog for the published repository.

### Notes

This release is focused on expanding the login surface area for demos and experimentation rather than changing the core tax-record business flow.

## [v4.1.0] - 2026-04-25

### Summary
Fourth-line TaxEase refresh that keeps the tax-record workflow intact while updating the published template to the latest `taxEaseItemp2` source snapshot.

### Highlights

- Kept the Spring Boot 3.3 and Java 17 baseline.
- Preserved the user-linked tax filing flow and admin approval workflow.
- Continued the OAuth2/Keycloak security configuration and Thymeleaf login page.
- Refreshed the tracked project tree from the new template snapshot.
- Rebuilt the README and changelog for the published repository.

### Notes

This release is a maintenance-style update of the same TaxEase API line, so the main change is the refreshed template snapshot rather than new business behavior.

## [v4.0.0] - 2026-04-25

### Summary
Fourth version of the TaxEase API that upgrades the project to Spring Boot 3, adds user-linked tax filings, and introduces OAuth2/Keycloak login configuration with a custom Thymeleaf login page.

### Highlights

- Upgraded the project to Spring Boot 3.3.
- Added `User` and `Role` models with user signup, lookup, update, and admin listing endpoints.
- Linked tax records to users through a many-to-one relationship.
- Added OAuth2 client, resource-server, and Keycloak issuer configuration.
- Added a custom `/login` page using Thymeleaf.
- Updated method-level authorization checks to support role and authority based access.

### Notes

This version broadens TaxEase from a secured tax-record API into a user-linked tax filing application with OAuth2 login support.

## [v3.0.0] - 2026-04-08

### Summary
Third version of the TaxEase API that refactors role-based authorization to use method-level security annotations.

### Highlights

- Enabled method-level security with `@EnableMethodSecurity`.
- Added `@PreAuthorize` annotations directly on controller methods.
- Moved role checks for normal-user and admin-only endpoints out of URL matcher configuration.
- Simplified the security filter chain to rely on authenticated requests plus method-level enforcement.
- Refreshed the README to position the project as a stronger Spring Security authorization showcase.

### Notes

This version improves the project’s learning value by demonstrating a cleaner and more scalable authorization style without changing the core tax-record workflow.

## [v2.0.0] - 2026-04-08

### Summary
Second version of the TaxEase API that upgrades the security model from a single form-login user to role-based HTTP Basic authentication.

### Highlights

- Replaced form login with HTTP Basic authentication.
- Added separate in-memory users for `NORMAL` and `ADMIN` roles.
- Restricted approve and reject endpoints to `ADMIN` users only.
- Restricted `/api/tax/all` to `NORMAL` users.
- Refreshed the README to present the project as a stronger security-focused REST showcase.

### Notes

This version improves the project’s learning value by introducing role-based authorization without changing the core tax-record workflow.

## [v1.0.0] - 2026-04-08

### Summary
Initial publication of the TaxEase API as a clean, portfolio-ready Spring Boot REST project.

### Highlights

- Added a recruiter-friendly README with API overview, features, run steps, security details, and project structure.
- Added a changelog for clear future version tracking.
- Cleaned IDE files, temporary build output, and template helper files before publishing.
- Preserved the original tax-record CRUD flow, username-based lookup, and filing approval workflow.

### Notes

This version establishes the project as a compact learning showcase for secure Spring Boot REST APIs backed by MySQL and JPA.
