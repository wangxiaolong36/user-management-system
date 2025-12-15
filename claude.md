# Claude.md - Project Context for AI Assistants

## Project Overview

This is a **User Management System** built with Spring Boot 3.2 and Java 17, implementing **Domain-Driven Design (DDD)** architecture patterns.

## Architecture Philosophy

The project strictly follows DDD principles with four distinct layers:

### 1. Domain Layer (Core Business Logic)
- **Location**: `domain/`
- **Purpose**: Contains pure business logic, independent of frameworks
- **Key Components**:
  - **Entities**: `User` - Contains business behavior and invariants
  - **Value Objects**: `UserId`, `Email` - Immutable, self-validating
  - **Repository Interfaces**: Define contracts without implementation details
  - **Domain Services**: `UserDomainService` - Cross-entity business logic

**Rules**:
- No dependencies on other layers
- Rich domain model (behavior, not just data)
- All business rules enforced here

### 2. Application Layer (Use Case Orchestration)
- **Location**: `application/`
- **Purpose**: Orchestrates domain objects to fulfill use cases
- **Key Components**:
  - **Application Services**: `UserApplicationService` - Transaction boundaries
  - **Commands**: `CreateUserCommand`, `UpdateUserCommand` - Intent
  - **DTOs**: `UserDTO` - Data contracts

**Rules**:
- No business logic (only orchestration)
- Manages transactions
- Converts between domain models and DTOs

### 3. Infrastructure Layer (Technical Details)
- **Location**: `infrastructure/`
- **Purpose**: Provides technical capabilities
- **Key Components**:
  - **JPA Entities**: `UserJpaEntity` - Persistence mapping
  - **Repository Implementations**: `UserRepositoryImpl` - Bridges domain to JPA
  - **Configuration**: Spring beans setup

**Rules**:
- Depends on domain layer
- Implements domain interfaces
- Contains framework-specific code

### 4. Interface Layer (External Communication)
- **Location**: `interfaces/`
- **Purpose**: Exposes application to external world
- **Key Components**:
  - **REST Controllers**: `UserController` - HTTP endpoints
  - **Request/Response DTOs**: API contracts
  - **Exception Handlers**: `GlobalExceptionHandler` - Error responses

**Rules**:
- Depends on application layer
- Handles protocol-specific concerns (HTTP, JSON)
- Validation of external input

## Design Patterns Used

1. **Repository Pattern**: Abstracts persistence
2. **Value Object Pattern**: Enforces validation and immutability
3. **Factory Method**: `User.create()` for entity creation
4. **DTO Pattern**: Separates domain models from API contracts
5. **Command Pattern**: `CreateUserCommand`, `UpdateUserCommand`

## Key Design Decisions

### Why Value Objects?
- `UserId`: Type safety, prevents string mistakes
- `Email`: Encapsulates validation logic, ensures consistency

### Why Separate DTOs?
- **Domain DTOs**: For application layer communication
- **Interface DTOs**: For REST API contracts
- Allows independent evolution of domain and API

### Why Domain Services?
- `UserDomainService.ensureEmailIsUnique()` - Business rule that requires repository
- Keeps domain logic out of application services

### Database Strategy
- **H2 in-memory**: For easy development and testing
- **JPA/Hibernate**: ORM for database abstraction
- **Dual model**: Domain entities vs JPA entities (clean separation)

## Code Organization Rules

### Domain Layer Must:
- Have zero framework dependencies
- Contain all business validation
- Use factory methods for entity creation
- Expose only immutable value objects

### Application Layer Must:
- Not contain business logic
- Mark transaction boundaries with `@Transactional`
- Convert between domain and DTOs
- Coordinate domain objects

### Infrastructure Layer Must:
- Never leak JPA entities to other layers
- Convert JPA entities to/from domain entities
- Implement domain repository interfaces

### Interface Layer Must:
- Validate input using Bean Validation (`@Valid`)
- Never expose domain entities directly
- Return consistent API response format

## Testing Strategy

- **Unit Tests**: Test domain logic in isolation
- **Integration Tests**: Test repository implementations
- **API Tests**: Test REST endpoints end-to-end

## Important Conventions

### Naming Conventions:
- Domain entities: `User`, `UserId`
- JPA entities: `UserJpaEntity`
- Application DTOs: `UserDTO`
- Commands: `CreateUserCommand`
- REST DTOs: `UserResponse`, `CreateUserRequest`

### Package Structure:
```
domain/
  model/       - Entities and Value Objects
  repository/  - Repository interfaces
  service/     - Domain services
application/
  dto/         - Application DTOs
  service/     - Application services
infrastructure/
  persistence/ - JPA entities and implementations
  config/      - Spring configuration
interfaces/
  rest/        - Controllers
  dto/         - REST DTOs
```

## API Design

- RESTful conventions
- JSON format
- Consistent response wrapper: `ApiResponse<T>`
- HTTP status codes: 200 (OK), 201 (Created), 400 (Bad Request), 404 (Not Found), 409 (Conflict)

## Dependencies

- **Spring Boot Starter Web**: REST API support
- **Spring Boot Starter Data JPA**: Database access
- **Spring Boot Starter Validation**: Input validation
- **H2 Database**: In-memory database
- **Lombok**: Boilerplate reduction

## Development Workflow

1. **Add Feature**:
   - Start with domain model
   - Add repository interface
   - Implement in infrastructure
   - Add application service
   - Expose via REST controller

2. **Modify Existing Feature**:
   - Update domain model first
   - Propagate changes outward

## AI Assistant Guidelines

When working on this project:

1. **Respect the Layers**: Never mix concerns between layers
2. **Domain First**: Business logic changes start in domain layer
3. **No Business Logic Leakage**: Keep business rules in domain, not services
4. **Maintain Separation**: Domain entities ≠ JPA entities ≠ DTOs
5. **Follow Naming**: Use established naming conventions
6. **Transaction Boundaries**: Mark in application services, not controllers
7. **Validation**: Domain validation for business rules, Bean Validation for input
8. **Immutability**: Value objects must be immutable

## Future Enhancements

Potential improvements:
- Add authentication and authorization
- Implement pagination for user lists
- Add search/filter capabilities
- Event sourcing for audit trail
- Add caching layer
- Implement CQRS pattern
- Add domain events
- Integration tests
- API documentation (Swagger/OpenAPI)

## Notes for Claude Code

This project demonstrates clean architecture principles. When making changes:
- Always consider which layer the change belongs to
- Maintain dependency direction (outer depends on inner)
- Keep domain layer pure and framework-agnostic
- Use meaningful commit messages describing the business value
