# User Management System

A Spring Boot application implementing user management functionality using Domain-Driven Design (DDD) architecture.

## Architecture

This project follows Domain-Driven Design (DDD) principles with a layered architecture:

### Layers

1. **Domain Layer** (`domain/`)
   - Contains the core business logic and rules
   - **Entities**: `User` - Rich domain model with business behavior
   - **Value Objects**: `UserId`, `Email` - Immutable objects with validation
   - **Repository Interfaces**: `UserRepository` - Persistence abstraction
   - **Domain Services**: `UserDomainService` - Complex business logic coordination

2. **Application Layer** (`application/`)
   - Orchestrates use cases and coordinates domain objects
   - **Application Services**: `UserApplicationService` - Use case implementation
   - **DTOs**: Data transfer objects for application layer communication
   - **Commands**: `CreateUserCommand`, `UpdateUserCommand`

3. **Infrastructure Layer** (`infrastructure/`)
   - Provides technical capabilities and external integrations
   - **Persistence**: JPA entities and repository implementations
   - **Configuration**: Spring configuration classes

4. **Interface Layer** (`interfaces/`)
   - Exposes the application to external consumers
   - **REST Controllers**: `UserController` - RESTful API endpoints
   - **Request/Response DTOs**: API contracts
   - **Exception Handlers**: Global error handling

## Features

- Create, read, update, and delete users
- User activation/deactivation
- Email and username uniqueness validation
- Input validation with meaningful error messages
- RESTful API with JSON responses
- In-memory H2 database for easy testing

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Maven**
- **Lombok**
- **Jakarta Validation**

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### H2 Console

Access the H2 database console at: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:userdb`
- Username: `sa`
- Password: (leave empty)

## API Endpoints

### Create User
```http
POST /api/users
Content-Type: application/json

{
  "username": "johndoe",
  "email": "john@example.com",
  "fullName": "John Doe"
}
```

### Get User by ID
```http
GET /api/users/{id}
```

### Get All Users
```http
GET /api/users
GET /api/users?activeOnly=true
```

### Update User
```http
PUT /api/users/{id}
Content-Type: application/json

{
  "username": "johndoe",
  "email": "john@example.com",
  "fullName": "John Doe"
}
```

### Activate User
```http
PUT /api/users/{id}/activate
```

### Deactivate User
```http
PUT /api/users/{id}/deactivate
```

### Delete User
```http
DELETE /api/users/{id}
```

## API Response Format

All API responses follow this format:

```json
{
  "success": true,
  "message": "Success message",
  "data": {
    // Response data
  }
}
```

## Project Structure

```
user-management-system/
├── src/
│   ├── main/
│   │   ├── java/com/example/usermanagement/
│   │   │   ├── domain/
│   │   │   │   ├── model/
│   │   │   │   │   ├── User.java
│   │   │   │   │   ├── UserId.java
│   │   │   │   │   └── Email.java
│   │   │   │   ├── repository/
│   │   │   │   │   └── UserRepository.java
│   │   │   │   └── service/
│   │   │   │       └── UserDomainService.java
│   │   │   ├── application/
│   │   │   │   ├── dto/
│   │   │   │   │   ├── UserDTO.java
│   │   │   │   │   ├── CreateUserCommand.java
│   │   │   │   │   └── UpdateUserCommand.java
│   │   │   │   └── service/
│   │   │   │       └── UserApplicationService.java
│   │   │   ├── infrastructure/
│   │   │   │   ├── persistence/
│   │   │   │   │   ├── UserJpaEntity.java
│   │   │   │   │   ├── UserJpaRepository.java
│   │   │   │   │   └── UserRepositoryImpl.java
│   │   │   │   └── config/
│   │   │   │       └── DomainConfig.java
│   │   │   ├── interfaces/
│   │   │   │   ├── rest/
│   │   │   │   │   ├── UserController.java
│   │   │   │   │   └── GlobalExceptionHandler.java
│   │   │   │   └── dto/
│   │   │   │       ├── CreateUserRequest.java
│   │   │   │       ├── UpdateUserRequest.java
│   │   │   │       ├── UserResponse.java
│   │   │   │       └── ApiResponse.java
│   │   │   └── UserManagementApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── README.md
└── claude.md
```

## Building for Production

```bash
mvn clean package
java -jar target/user-management-system-1.0.0.jar
```

## Testing

```bash
mvn test
```

## Domain-Driven Design Highlights

- **Rich Domain Model**: The `User` entity contains business logic and invariants
- **Value Objects**: `Email` and `UserId` encapsulate validation and ensure type safety
- **Repository Pattern**: Clean separation between domain and persistence
- **Domain Services**: Handle complex business rules that span multiple entities
- **Application Services**: Orchestrate use cases without containing business logic
- **Dependency Inversion**: Domain layer has no dependencies on infrastructure

## License

This project is created for demonstration purposes.
