# Employee Management System

A RESTful Employee Management System built using **Java 21 and Spring Boot**. This project demonstrates backend development skills, REST API design, database integration, JWT authentication, role-based authorization, and automated testing.

## Features

- Employee CRUD operations
- Pagination and sorting
- Employee search and filtering
- JWT-based authentication
- User registration and login
- Role-based access control (ADMIN and USER)
- Password encryption using BCrypt
- Input validation and centralized exception handling
- Swagger/OpenAPI documentation
- Unit and integration testing

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot | Backend framework |
| Spring Data JPA | Database operations |
| Spring Security | Authentication and authorization |
| JWT | Token-based authentication |
| MySQL | Database |
| H2 | Testing database |
| Maven | Build and dependency management |
| Swagger / OpenAPI | API documentation |
| JUnit and Mockito | Automated testing |

## Project Architecture

The application follows a layered architecture:

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains business logic.
- **Repository:** Handles database operations.
- **Entity:** Represents database tables.
- **DTO:** Transfers request and response data.
- **Security:** Handles JWT authentication and authorization.
- **Exception:** Provides centralized exception handling.
- **Config:** Contains application and security configuration.

## API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Authenticate and receive JWT |

### Employee Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | Get employees with pagination and sorting |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| GET | `/api/employees/search` | Search and filter employees |

## Security

- Users authenticate using username and password.
- Passwords are stored using BCrypt hashing.
- Successful login returns a JWT.
- Protected API requests require a Bearer token.
- ADMIN users can delete employees.
- USER users cannot delete employees.

## Getting Started

### Prerequisites

- Java 21
- MySQL
- Maven (or the included Maven Wrapper)
- Git

### Clone the Repository

```bash
git clone https://github.com/ishika2802/employee-management-system.git
cd employee-management-system
```

### Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE employee_management;
```

Configure your database connection using environment variables:

```text
DB_URL=jdbc:mysql://localhost:3306/employee_management
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password
```

Configure the admin bootstrap credentials using your application's supported environment variables. Never commit actual passwords, JWT secrets, or other credentials.

### Run the Application

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Use the local profile if your database configuration is stored in the local profile:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local"
```

### Swagger API Documentation

Once the application starts, open:

`http://localhost:8080/swagger-ui/index.html`

## Running Tests

Execute:

```bash
./mvnw clean test
```

On Windows:

```powershell
.\mvnw.cmd clean test
```

The project includes unit and integration tests covering employee operations and security behavior.

##Screenshots
### Swagger API Overview
![Swagger Overview](screenshots\Swagger_Overview.png)

### Authentication APIs
![Authentication APIs](screenshots\Authentication_APIs.png)

### Employee APIs
![Employee APIs](screenshots\Employee_management_apis.png)

### JWT Authorization
![JWT Authorization](screenshots\jwt-authorization.png)

## Author

**Ishika Patel**

Java Backend Developer | QA Automation Engineer

GitHub: https://github.com/ishika2802