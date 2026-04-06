# Finance Data Processing and Access Control Backend

## Overview
This backend system is designed for a finance dashboard where users can manage financial records with Role-Based Access Control (RBAC). It provides endpoints for transaction management, user authentication, and data aggregation for dashboard summaries.

## Tech Stack
- **Framework**: Spring Boot 3.2.1 (Java 17)
- **Security**: Spring Security 6 with JWT (JSON Web Tokens)
- **Database**: H2 (In-memory) for easy testing and development
- **ORM**: Spring Data JPA (Hibernate)
- **Documentation**: SpringDoc OpenAPI / Swagger UI
- **Utilities**: Lombok, Validation API

## Project Structure
- `src/main/java/com/zorvyn/demo/model`: Domain entities (User, FinanceRecord, Enums)
- `src/main/java/com/zorvyn/demo/security`: JWT and Security configurations
- `src/main/java/com/zorvyn/demo/controller`: REST API endpoints
- `src/main/java/com/zorvyn/demo/service`: Business logic layer
- `src/main/java/com/zorvyn/demo/dto`: Data Transfer Objects for API requests/responses
- `src/main/java/com/zorvyn/demo/exception`: Global exception handling

## Performance & Features
1. **RBAC (Role-Based Access Control)**:
   - **Viewer**: Read-only access to records and dashboard summaries.
   - **Analyst**: Can create and read records.
   - **Admin**: Full control (Create, Update, Delete, User Management).
2. **Dashboard Summary API**: Provides real-time aggregated data:
   - Total Income
   - Total Expenses
   - Net Balance
   - Category-wise totals
3. **Security**:
   - Stateless JWT Authentication.
   - Encrypted passwords using BCrypt.
4. **API Documentation**: Interactive Swagger UI at `/swagger-ui.html`.

## Getting Started
1. **Prerequisites**: JDK 21 installed.
2. **Run the application**:
   ```bash
   ./mvnw spring-boot:run
   ```
3. **Access APIs**:
   - Base URL: `http://localhost:8081/api/v1`
   - Swagger UI: `http://localhost:8081/swagger-ui.html`
   - H2 Console: `http://localhost:8081/h2-console` (JDBC URL: `jdbc:h2:mem:financedb`)

## Pre-loaded Users
For quick testing, the system initializes with:
- `admin` / `admin123` (Full Access)
- `analyst` / `analyst123` (Read/Write)
- `viewer` / `viewer123` (Read-only)

## API Endpoints Summary
- **Authentication**: `POST /api/v1/auth/register`, `POST /api/v1/auth/login`
- **Dashboard**: `GET /api/v1/dashboard/summary`
- **Transactions**: 
  - `GET /api/v1/records` (All)
  - `POST /api/v1/records` (Analyst/Admin)
  - `PUT /api/v1/records/{id}` (Admin only)
  - `DELETE /api/v1/records/{id}` (Admin only)
