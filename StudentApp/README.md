# Student CRUD - Spring Boot + JDBC + PostgreSQL

A layered Spring Boot REST API that performs CRUD operations on a `students` table
using **JdbcTemplate** (no Hibernate / ORM).

---

## Project Structure

```
StudentApp/
├── pom.xml
└── src/main/
    ├── java/com/example/studentapp/
    │   ├── StudentAppApplication.java          ← Entry point
    │   ├── model/
    │   │   └── Student.java                    ← Entity (id, name, email, course)
    │   ├── repository/
    │   │   ├── StudentRepository.java          ← Interface
    │   │   └── StudentRepositoryImpl.java      ← JdbcTemplate implementation
    │   ├── service/
    │   │   └── StudentService.java             ← Business logic + validation
    │   └── controller/
    │       ├── StudentController.java          ← REST endpoints
    │       └── GlobalExceptionHandler.java     ← Centralised error responses
    └── resources/
        ├── application.properties              ← DB connection config
        └── schema.sql                          ← Table creation script
```

---

## Setup Instructions

### 1. PostgreSQL — Create DB & Table
```sql
CREATE DATABASE studentdb;
\c studentdb
-- then run the contents of src/main/resources/schema.sql
```

### 2. Configure application.properties
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/studentdb
spring.datasource.username=postgres
spring.datasource.password=your_password
```

### 3. Run the Application
```bash
mvn spring-boot:run
```
The server starts at **http://localhost:8080**

---

## REST API Endpoints

| Method | URL                  | Description           | Request Body             |
|--------|----------------------|-----------------------|--------------------------|
| POST   | `/students`          | Create a student      | `{ name, email, course }`|
| GET    | `/students`          | Get all students      | —                        |
| GET    | `/students/{id}`     | Get student by ID     | —                        |
| PUT    | `/students/{id}`     | Update a student      | `{ name, email, course }`|
| DELETE | `/students/{id}`     | Delete a student      | —                        |

---

## Example cURL Commands

```bash
# Create
curl -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Rahul Sharma","email":"rahul@example.com","course":"Computer Science"}'

# Get all
curl http://localhost:8080/students

# Get by ID
curl http://localhost:8080/students/1

# Update
curl -X PUT http://localhost:8080/students/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Rahul Kumar","email":"rahul@example.com","course":"Data Science"}'

# Delete
curl -X DELETE http://localhost:8080/students/1
```

---

## Architecture (Layered)

```
HTTP Request
     │
     ▼
StudentController       ← Handles HTTP, returns ResponseEntity
     │
     ▼
StudentService          ← Business logic, input validation
     │
     ▼
StudentRepositoryImpl   ← JdbcTemplate SQL queries
     │
     ▼
PostgreSQL Database
```
