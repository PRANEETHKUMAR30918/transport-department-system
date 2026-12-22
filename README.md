# Transport Department System

A Java 17 and Spring Boot 3.4 REST backend for managing core transport department records.

## Implemented modules

- Citizen profiles with email uniqueness checks.
- Vehicle registrations with owner-citizen validation.
- Driving licence applications linked to citizens.
- Route permits linked to registered vehicles.
- Shared audit timestamps, request validation, pagination and consistent API errors.

## Run locally

Prerequisites: JDK 17 and Maven 3.9+.

    mvn spring-boot:run

The default local profile uses an in-memory H2 database. The H2 console is available at /h2-console during local development. Data is temporary and disappears when the application stops.

## REST endpoints

| Resource | Endpoint |
|---|---|
| Citizens | /api/citizens |
| Vehicles | /api/vehicles |
| Driving licences | /api/licences |
| Route permits | /api/permits |

Collection GET endpoints accept page and size query parameters. Page size is limited to 100. Use POST to create, GET /{id} to retrieve, PUT /{id} to update and DELETE /{id} to remove a record.

## Production configuration

Activate the prod profile and supply DATABASE_URL, DATABASE_USERNAME and DATABASE_PASSWORD for PostgreSQL. Production deployment still requires authentication and authorization, database migrations, security review, monitoring and backup procedures. Do not use real citizen data until those controls are implemented, and never expose the H2 console publicly.
