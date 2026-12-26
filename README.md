# Employee Management System

A RESTful Employee Management System built with **Java 21 and Spring Boot**. This project demonstrates backend engineering, REST API development, database integration, JWT authentication, role-based authorization, automated testing and cloud deployment.

## 🚀 Live Demo

| Resource | Link |
|---|---|
| Live Application | [Employee Management System](https://employee-management-system-2ik6.onrender.com/) |
| Swagger API Documentation | [Explore APIs](https://employee-management-system-2ik6.onrender.com/swagger-ui/index.html) |
| GitHub Repository | [Source Code](https://github.com/ishika2802/employee-management-system) |

> **Note:** The application uses Render's free hosting tier. The service may sleep after inactivity, so the first request can take longer to respond.

## ✨ Features

- Employee CRUD operations
- Pagination and sorting
- Employee search and filtering
- JWT-based authentication
- User registration and login
- Role-based access control (ADMIN and USER)
- Password hashing using BCrypt
- Input validation
- Centralized exception handling
- Swagger/OpenAPI documentation
- Unit and integration testing
- Docker containerization
- Cloud deployment

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot | Backend framework |
| Spring Data JPA | Database operations |
| Spring Security | Authentication and authorization |
| JWT | Token-based authentication |
| MySQL-compatible TiDB | Cloud database |
| MySQL | Local development database |
| H2 | Testing database |
| Maven | Build and dependency management |
| Docker | Containerization |
| Render | Application hosting |
| Swagger / OpenAPI | API documentation |
| JUnit and Mockito | Automated testing |
| Git and GitHub | Version control |

## 🏗️ Application Architecture

The application follows a layered architecture to maintain separation of concerns and improve maintainability.

```mermaid
flowchart TD
    A[Client / Swagger UI] --> B[REST Controllers]
    B --> C[Spring Security / JWT]
    C --> D[Service Layer]
    D --> E[Repository Layer]
    E --> F[(TiDB / MySQL Database)]
    D --> G[Exception Handling]
```

### Project Layers

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and responses |
| Service | Implements business logic |
| Repository | Performs database operations |
| Entity | Represents database tables |
| DTO | Transfers request and response data |
| Security | Handles JWT authentication and authorization |
| Config | Contains application and security configuration |
| Exception | Handles application exceptions centrally |

## 🔐 Authentication and Authorization

The application uses Spring Security and JWT for securing REST APIs.

- Users authenticate using username and password.
- Passwords are stored using BCrypt hashing.
- Successful login returns a JWT.
- Protected endpoints require a Bearer token.
- ADMIN users have permission to delete employees.
- USER users are restricted from deleting employees.

### Role Permissions

| Operation | ADMIN | USER |
|---|---|---|
| View employees | Yes | Yes |
| Create employees | Yes | Yes |
| Update employees | Yes | Yes |
| Delete employees | Yes | No |

## 📡 API Endpoints

### Authentication APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Authenticate and receive JWT |

### Employee Management APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | Retrieve employees with pagination and sorting |
| GET | `/api/employees/{id}` | Retrieve employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| GET | `/api/employees/search` | Search and filter employees |


## System Architecture

The Employee Management System follows a layered architecture with JWT-based authentication and role-based authorization.

```mermaid
flowchart TB
    A["API Clients<br/>Postman / Swagger UI"] --> B["Render Cloud Hosting"]

    B --> C["Spring Boot REST API"]

    C --> D["JWT Authentication Filter"]
    D --> E["Spring Security<br/>ADMIN / USER"]

    E --> F["Controller Layer"]
    F --> G["Service Layer"]
    G --> H["Repository Layer"]
    H --> I[("TiDB Cloud<br/>MySQL Database")]

    subgraph Application["Spring Boot Application"]
        D
        E
        F
        G
        H
    end

    J["Docker Container"] -. "Packages and runs" .-> C

    F --> K["Global Exception Handler"]
    G --> K
```

### Architecture Components

| Component | Responsibility |
|---|---|
| Postman / Swagger | API testing and documentation |
| Render | Cloud application hosting |
| Spring Security | Authentication and authorization |
| JWT Filter | Validates bearer tokens |
| Controller | Handles REST API requests |
| Service | Implements business logic |
| Repository | Database operations |
| TiDB Cloud | MySQL-compatible data storage |
| Docker | Application containerization |


## API Documentation

Base URL:

```text
https://employee-management-system-2ik6.onrender.com
```

All employee endpoints require JWT authentication using the Bearer token, except authentication endpoints.

### 1. Authentication APIs

#### Register User

`POST /api/auth/register`

Request:
```json
{
  "username": "testuser",
  "email": "test@example.com",
  "password": "Password123"
}
```

Expected response: `201 Created`

#### Login

`POST /api/auth/login`

Request:
```json
{
  "username": "testuser",
  "password": "Password123"
}
```

Expected response: `200 OK`

Response:
```json
{
  "token": "<JWT_TOKEN>",
  "username": "testuser",
  "role": "USER"
}
```

### 2. Employee APIs

**Authorization:** Bearer JWT token required.

#### Create Employee

`POST /api/employees`

Request:
```json
{
  "firstName": "Ishika",
  "lastName": "Patel",
  "email": "ishika.patel@example.com",
  "department": "Engineering",
  "designation": "QA Engineer",
  "salary": 65000,
  "joiningDate": "2026-12-01",
  "active": true
}
```

Expected response: `201 Created`

#### Get All Employees

`GET /api/employees?page=0&size=10&sortBy=id&direction=asc`

Expected response: `200 OK`

Returns a paginated list of employees.

#### Get Employee by ID

`GET /api/employees/{id}`

Example: `GET /api/employees/1`

Expected response: `200 OK`

#### Update Employee

`PUT /api/employees/{id}`

Request:
```json
{
  "firstName": "Ishika",
  "lastName": "Patel",
  "email": "ishika.patel@example.com",
  "department": "Engineering",
  "designation": "Senior QA Engineer",
  "salary": 72000,
  "joiningDate": "2026-12-01",
  "active": true
}
```

Expected response: `200 OK`

#### Delete Employee

`DELETE /api/employees/{id}`

Expected response: `204 No Content`

**Access:** ADMIN only.

#### Search Employees

`GET /api/employees/search?department=Engineering&page=0&size=10`

Supports filtering by:
- First name
- Last name
- Department
- Active status

Supports pagination and sorting.

Expected response: `200 OK`

### 3. Security and Authorization

| Scenario | Expected HTTP Status |
|---|---:|
| Access employee API without token | 401 Unauthorized |
| Access employee API with invalid token | 401 Unauthorized |
| USER accesses employee API | 200 OK |
| USER attempts employee deletion | 403 Forbidden |
| ADMIN deletes employee | 204 No Content |

### 4. Common HTTP Status Codes

| Status | Meaning |
|---|---|
| 200 | Request successful |
| 201 | Resource created |
| 204 | Resource deleted successfully |
| 400 | Validation error |
| 401 | Authentication required or invalid |
| 403 | Insufficient permissions |
| 404 | Employee not found |
| 409 | Duplicate email conflict |

For request and response schemas, parameters and interactive API testing, visit the [Swagger documentation](https://employee-management-system-2ik6.onrender.com/swagger-ui/index.html).

## 🐳 Run Using Docker

### Prerequisites

- Docker Desktop
- Git

### 1. Clone the repository

```bash
git clone https://github.com/ishika2802/employee-management-system.git

cd employee-management-system
```

### 2. Configure environment variables

Create a `.env` file in the project root using `.env.example` as a reference.

Configure the following variables with your own credentials:

```dotenv
DB_PASSWORD=your_database_password
MYSQL_ROOT_PASSWORD=your_mysql_root_password
JWT_SECRET=your_secure_jwt_secret
APP_ADMIN_USERNAME=admin
APP_ADMIN_EMAIL=admin@example.com
APP_ADMIN_PASSWORD=your_secure_admin_password
```

Never commit your actual `.env` file or expose credentials in source control.

### 3. Start the application

```bash
docker compose up --build -d
```

### 4. Access the application

Application:

```text
http://localhost:8080
```

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

### 5. Stop the application

```bash
docker compose down
```

To stop the containers without deleting the database volume:

```bash
docker compose down
```

## 💻 Run Locally Without Docker

### Prerequisites

- Java 21
- MySQL
- Maven or included Maven Wrapper
- Git

### 1. Clone the repository

```bash
git clone https://github.com/ishika2802/employee-management-system.git

cd employee-management-system
```

### 2. Create the database

```sql
CREATE DATABASE employee_management;
```

### 3. Configure database environment variables

Configure the database connection and application secrets in your local environment.

```text
DB_URL=jdbc:mysql://localhost:3306/employee_management
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password
JWT_SECRET=your_secure_jwt_secret
```

Also configure the admin bootstrap variables shown in `.env.example`.

### 4. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local"
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

### 5. Open Swagger UI

```text
http://localhost:8080/swagger-ui/index.html
```

## 🧪 Running Tests

Execute the following command:

```bash
./mvnw clean test
```

On Windows:

```powershell
.\mvnw.cmd clean test
```

The project includes unit and integration tests covering employee operations, controller behavior and security scenarios.

## ☁️ Deployment Architecture

The application is deployed using Docker on Render and uses TiDB Cloud Starter as its cloud database.

```mermaid
flowchart LR
    A[GitHub Repository] --> B[Render]
    B --> C[Docker Container]
    C --> D[Spring Boot REST API]
    D --> E[TiDB Cloud]
```

### Deployment Components

- **GitHub:** Source code and version control.
- **Render:** Docker-based application hosting.
- **TiDB Cloud:** MySQL-compatible cloud database.
- **Docker:** Consistent application packaging.

## 🔒 Security Best Practices

- Store credentials in environment variables.
- Never commit `.env` files or production secrets.
- Use strong JWT signing secrets.
- Use HTTPS for cloud communication.
- Restrict database privileges.
- Protect sensitive application endpoints.

## 👩‍💻 Author

**Ishika Patel**

Java Backend Developer | QA Automation Engineer

[GitHub Profile](https://github.com/ishika2802)

---

*This project was developed as a backend engineering portfolio project to demonstrate REST API development, authentication, authorization, database integration, automated testing and cloud deployment.*
