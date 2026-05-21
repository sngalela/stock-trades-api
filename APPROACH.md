# Implementation Approach

## Application Structure
The application follows a standard layered architecture enhanced with best practices:
- **Controller Layer**: Handles HTTP requests and response formatting. Uses `@RestControllerAdvice` for global exception handling.
- **DTO Layer**: Implements the Data Transfer Object pattern to decouple the internal domain model from the external API contract.
- **Service Layer**: Contains business logic, including price aggregation and date range filtering. Returns DTOs to the controller.
- **Mapper Layer**: Dedicated utility for clean, type-safe conversion between Entities and DTOs.
- **Repository Layer**: Uses Spring Data JPA with an H2 in-memory database.
- **Model Layer**: Pure JPA entities (`Trade`, `User`) managed by Lombok to eliminate boilerplate (Getters, Setters, Builders).

## Trade-offs and Decisions
- **DTO Pattern**: Decided to implement DTOs to provide a stable API contract that can evolve independently of the database schema.
- **Boilerplate Reduction**: Used Lombok (`@Data`, `@Builder`, `@RequiredArgsConstructor`) to improve code readability and maintainability.
- **Exception Handling**: Implemented custom exceptions (`ResourceNotFoundException`, `DuplicateTradeIdException`) and a global handler. This ensures consistent error responses (JSON body with message) across all endpoints.
- **Concurrency**: Relied on database unique constraints for trade IDs. The `TradeService` explicitly checks for existence before saving to provide a clean `400 Bad Request` via custom exception handling.
- **Date Handling**: All timestamps are GMT. Used `LocalDateTime` with `@JsonFormat` for trade payloads and `LocalDate` with `@DateTimeFormat` for query parameters.
- **No Trades in Range**: For the `GET /stocks/{stockSymbol}/price` endpoint, the service first verifies symbol existence. If the symbol exists but no trades are found in the range, it returns a 200 OK with a descriptive message, fulfilling the contract's specific requirement for empty periods.

## Testing Strategy
- **Unified Test Execution**: Configured `maven-surefire-plugin` in `pom.xml` to execute both the verification and service test suites during the standard `mvn test` lifecycle.
- **Controller Test Suite**: Configured the main `com.dvtsoftware.stocktrade.controller.TestSuite` to run verification tests in the specific order required by the assessment.
- **Service Test Suite**: Created a separate `com.dvtsoftware.stocktrade.service.ServiceTestSuite` to isolate business logic tests.
- **Database Isolation**: Implemented a custom `DatabaseCleanupListener` (registered via `spring.factories`) to manage database state between test classes. This ensures that:
    - Each test class starts with a clean database.
    - `StocksControllerTest` correctly maintains the state seeded by `TradesControllerTest` (the listener skips cleanup for this specific class).
    - Database constraints (cascades) were adjusted to allow safe truncation without affecting relational integrity.
- **Custom Unit Tests**: `TradeServiceTest` covers:
    - Normal case for price stats retrieval (returning DTOs).
    - Handling of empty result sets within a date range.
    - Proper exception throwing when a stock symbol is missing.
    - Verification of stock existence logic.

## Operational Readiness
- **Health Checks**: Integrated Spring Boot Actuator to provide `/actuator/health`, `/actuator/health/liveness`, and `/actuator/health/readiness` endpoints. This enables automated health monitoring and lifecycle management by orchestration tools.
