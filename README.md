# Stock Trades API

This project provides a REST API for managing stock trade transactions, allowing users to store and query buy/sell records.

## Deliverable
This repository contains a Spring Boot application that implements the required stock trading functionality. It includes the application source code, verification tests, and documentation.

## How to Run the Application

### Prerequisites
- **JDK 21**
- **Maven 3.x**

### Build
To compile the project and install dependencies, run:
```bash
mvn clean install
```

### Run
To start the application:
```bash
mvn spring-boot:run
```
The application will listen on port **8000** by default.

### API Base Path
The API is mounted at the root (`/`). 
Example: `GET http://localhost:8000/trades`

## Tests
To run all tests (including verification and service suites):
```bash
mvn clean test
```
The verification suite is configured via `src/test/resources/application.properties`.

### Health and Monitoring
The application includes health check endpoints:
- **Liveness**: `GET http://localhost:8000/actuator/health/liveness`
- **Readiness**: `GET http://localhost:8000/actuator/health/readiness`

## Implementation Approach
A detailed explanation of the design decisions and technical choices made during development can be found in the [APPROACH.md](APPROACH.md) file.

**Key areas covered in the approach document:**
- **Layered Architecture**: Use of Controller, Service, DTO, and Repository layers for clean separation of concerns.
- **Data Integrity**: Handling of concurrent trade creation and unique ID constraints.
- **Error Handling**: Implementation of a global exception handler for consistent API responses.
- **Business Logic**: Implementation details for price aggregation and date-based filtering.
- **Testing Strategy**: Overview of unit and integration tests.
