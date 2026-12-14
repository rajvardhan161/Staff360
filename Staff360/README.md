# Staff360 — Enterprise Employee Management System

**360° Workforce Management & HR Automation**

A local Java 21 / Spring Boot demonstration of employee lifecycle and leave approval workflows. Uses Spring MVC, JPA, Hibernate, Bean Validation, H2 and a responsive vanilla JavaScript dashboard. PostgreSQL is optional.

## Run locally
Install JDK 21 and Maven 3.9+, then from the project root:

```sh
mvn clean test
mvn spring-boot:run
```
Open http://localhost:8080 . Add an employee, submit a future leave request, approve it, and check the leave balance. H2 persists data in `data/` (ignored by Git).

## Design
Browser → REST controller → transactional service → JPA repository → database.
Employees are deactivated rather than deleted to preserve leave history. Each new employee has 20 calendar days of leave. The service rejects overlapping requests, invalid dates and repeat decisions; approvals lock the employee and request records and deduct balance in the same transaction. Email is immutable after creation.

## REST API
- GET /api/employees — directory
- POST /api/employees — name, email, department, designation
- PUT /api/employees/{id} — name, department, designation, active
- GET /api/leaves — requests
- POST /api/leaves — employeeId, startDate, endDate, reason
- PATCH /api/leaves/{id} — status APPROVED or REJECTED

## PostgreSQL (optional)
Create a database and set DB_URL (jdbc:postgresql://localhost:5432/staff360), DB_USER and DB_PASSWORD environment variables before starting. No credentials are committed.

## Verification and scope
Integration tests cover balance deduction, duplicate approval and overlapping requests. GitHub Actions runs Maven verification on push. This is a local learning prototype: no login, RBAC, attendance, production security, deployment or React frontend has been implemented. The server binds to localhost only. Do not expose it publicly or use real employee data. Production improvements include authentication, authorization, audit trails, database migrations and pagination.

Before submitting as portfolio work, run the tests, review the code, customize the project and accurately describe your own contributions.
