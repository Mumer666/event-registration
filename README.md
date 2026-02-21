# Event Registration System

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database
- Optimistic Locking

## How to Run
mvn spring-boot:run

Access:
http://localhost:8080

H2 Console:
http://localhost:8080/h2-console

## API Endpoints
POST   /events
GET    /events
GET    /events/{id}
POST   /events/{id}/register
DELETE /events/{id}/register?userEmail=...

## Concurrency Handling
- Optimistic locking using @Version
- Unique DB constraint for idempotency
- Retry logic on concurrent updates

## Assumptions
- No authentication
- Event time validation basic
- UUID used for primary keys
