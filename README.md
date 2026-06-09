# Spring API

A RESTful API built with Spring Boot, featuring JWT authentication, JPA persistence, and full CRUD operations.

## Tech Stack

- Java 17
- Spring Boot 3.5
- Spring Security + JWT
- Spring Data JPA + Hibernate
- PostgreSQL
- Flyway
- Swagger / OpenAPI 3

## Getting Started

### Prerequisites

- Java 17
- PostgreSQL
- Maven

### Setup

1. Clone the repository
2. Create a PostgreSQL database named `spring-api`
3. Update `src/main/resources/application.properties` with your credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/spring-api
spring.datasource.username=your_username
spring.datasource.password=your_password
```

4. Run the application:

```bash
./mvnw spring-boot:run
```

### Docker

```bash
docker-compose up --build
```

## API Documentation

Swagger UI available at: `http://localhost:8080/swagger-ui/index.html`

## Endpoints

### Auth

| Method | Endpoint         | Description             | Auth   |
| ------ | ---------------- | ----------------------- | ------ |
| POST   | `/auth/register` | Register a new user     | Public |
| POST   | `/auth/login`    | Login and get JWT token | Public |

### Users

| Method | Endpoint              | Description              | Auth     |
| ------ | --------------------- | ------------------------ | -------- |
| GET    | `/users`              | Get all users            | Required |
| GET    | `/users/{id}`         | Get user by ID           | Required |
| POST   | `/users`              | Create a user            | Required |
| DELETE | `/users/{id}`         | Delete a user            | Required |
| GET    | `/users/search?name=` | Search users by name     | Required |
| GET    | `/users/age/{age}`    | Get users older than age | Required |

## Authentication

Register and login to get a JWT token, then include it in the `Authorization` header:

```
Authorization: Bearer <your_token>
```
