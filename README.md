# RESTful Users API

A RESTful User Management API built with Spring Boot that provides CRUD operations with a clean layered architecture. The project follows backend development best practices using DTOs, validation, exception handling, and PostgreSQL for data persistence.

## Features

- Create, Read, Update, and Delete users
- RESTful API design
- Layered architecture
- DTO based request and response handling
- Input validation using Jakarta Validation
- Global exception handling
- PostgreSQL database integration
- Spring Data JPA for database operations
- Password hashing using Spring Security
- Maven based project structure

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Spring Security
- PostgreSQL
- Hibernate
- Maven
- Lombok

## Project Structure

```
src
├── controller
├── service
├── repository
├── model
├── dto
├── exception
└── config
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /users | Create a new user |
| GET | /users | Get all users |
| GET | /users/{id} | Get user by ID |
| PUT | /users/{id} | Update user |
| DELETE | /users/{id} | Delete user |

## Getting Started

### Prerequisites

- Java 21
- Maven
- PostgreSQL


### Configure the Database

Update the database credentials in `application.properties`.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/users_db
spring.datasource.username=postgres
spring.datasource.password=your_password
```

### Run the Application

```bash
mvn spring-boot:run
```

The application will start on:

```
http://localhost:8080
```

## Future Improvements

- JWT Authentication
- Role Based Authorization
- Pagination and Sorting
- API Documentation with Swagger
- Unit and Integration Testing
- Docker Support

## Author

Hitarth Parekh