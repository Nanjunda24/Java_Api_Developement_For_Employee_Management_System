# Employee Management System API

A backend REST API built with **Spring Boot 4**, **Spring Data JPA**, and **MySQL**. It supports creating, reading, updating, and deleting employee records.

## Features

- Register a new employee
- Retrieve all employees
- Retrieve an employee by ID
- Update complete employee details
- Update only an employee's phone number
- Delete an employee by ID
- Return structured error responses for employee-not-found and general exceptions

## Technology Stack

- Java 21
- Spring Boot 4.0.10
- Spring Web MVC
- Spring Data JPA / Hibernate
- MySQL
- Maven

## Project Structure

```text
src/main/java/com/telusko/emp/
├── EmployeeManagementSystemApplication.java  # Application entry point
├── restapi/
│   └── EmployeeApi.java                      # REST endpoints
├── service/
│   ├── IEmployee.java                        # Service contract
│   └── EmployeeService.java                  # Business logic
├── repo/
│   └── EmployeeRepo.java                     # JPA repository
├── model/
│   └── Employee.java                         # Employee entity
├── exception/
│   └── EmployeeNotFoundException.java        # Not-found exception
└── advice/
    ├── EmployeeRestControllerAdvice.java     # Global exception handling
    └── ErrorDetails.java                     # Error response model
```

## Requirements

- JDK 21
- Maven 3.6 or newer (or the included Maven wrapper)
- MySQL 8.x or compatible MySQL server
- Git, if you want to push the project to GitHub

## Database Setup

Create a MySQL database named `Employee`:

```sql
CREATE DATABASE Employee;
```

The application uses Hibernate's `ddl-auto=update`, so the `employee` table is created or updated automatically when the application starts.

## Configuration

The application configuration is in `src/main/resources/application.properties`.

```properties
spring.application.name=EmployeeManagementSystem
server.port=8888

spring.datasource.url=jdbc:mysql://localhost:3306/Employee
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.jpa.hibernate.ddl-auto=update
```

Replace `YOUR_MYSQL_USERNAME` and `YOUR_MYSQL_PASSWORD` with your local MySQL credentials. For a public GitHub repository, do not commit real database passwords. Prefer environment variables or a local untracked configuration file.

For example, the database settings can be supplied as environment variables:

```powershell
$env:SPRING_DATASOURCE_URL="jdbc:mysql://localhost:3306/Employee"
$env:SPRING_DATASOURCE_USERNAME="root"
$env:SPRING_DATASOURCE_PASSWORD="YOUR_MYSQL_PASSWORD"
```

## Run the Application

From the project root:

```powershell
.\mvnw.cmd spring-boot:run
```

If Maven is installed globally:

```powershell
mvn spring-boot:run
```

The API is available at:

```text
http://localhost:8888/EmployeeManagementSystem
```

## Employee Data Model

```json
{
  "id": 1,
  "name": "Nanjunda",
  "age": 25,
  "mail": "nanjunda@example.com",
  "phoneNumber": 9876543210,
  "salary": 50000.0,
  "address": "Bangalore"
}
```

The `id` is generated automatically during registration. It is required when updating an existing employee.

## API Endpoints

Base URL:

```text
http://localhost:8888/EmployeeManagementSystem
```

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/register-employee` | Register an employee |
| `GET` | `/get-all-employee` | Retrieve all employees |
| `GET` | `/get-employeeById?id={id}` | Retrieve an employee by ID |
| `PUT` | `/update-employee` | Update an existing employee |
| `PATCH` | `/update-phone-number/{id}/{mobile}` | Update an employee's phone number |
| `DELETE` | `/delete-emplyee?id={id}` | Delete an employee by ID |

### Register an Employee

```http
POST /EmployeeManagementSystem/register-employee
Content-Type: application/json
```

```json
{
  "name": "Nanjunda",
  "age": 25,
  "mail": "nanjunda@example.com",
  "phoneNumber": 9876543210,
  "salary": 50000.0,
  "address": "Bangalore"
}
```

Response status: `201 Created`

### Get All Employees

```http
GET /EmployeeManagementSystem/get-all-employee
```

Response status: `200 OK`

### Get an Employee by ID

```http
GET /EmployeeManagementSystem/get-employeeById?id=1
```

Response status: `200 OK`

### Update an Employee

```http
PUT /EmployeeManagementSystem/update-employee
Content-Type: application/json
```

```json
{
  "id": 1,
  "name": "Nanjunda K M",
  "age": 26,
  "mail": "nanjunda@example.com",
  "phoneNumber": 9876543210,
  "salary": 55000.0,
  "address": "Bangalore"
}
```

Response status: `200 OK`

### Update a Phone Number

```http
PATCH /EmployeeManagementSystem/update-phone-number/1/9876543211
```

Response status: `200 OK`

### Delete an Employee

```http
DELETE /EmployeeManagementSystem/delete-emplyee?id=1
```

Response status: `200 OK`

## Error Responses

Employee-not-found errors are handled by `EmployeeRestControllerAdvice`.

```json
{
  "statusCode": 404,
  "msg": "Employee is not found!!!",
  "date": "2026-12-13T09:27:38"
}
```

The current implementation sends HTTP `400 Bad Request` for both employee-not-found and general exceptions, while the JSON body contains `statusCode: 404` for a not-found error.

## Build and Test

Build the application:

```powershell
.\mvnw.cmd clean package
```

Run tests:

```powershell
.\mvnw.cmd test
```

The generated JAR is placed in the `target` directory.

## Push to GitHub

Initialize Git if the project is not already a repository:

```powershell
git init
git add .
git commit -m "Add Employee Management System backend API"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
git push -u origin main
```

Before committing, confirm that `src/main/resources/application.properties` does not contain a real database password. If it already contains credentials, replace them with environment-variable placeholders and remove them from Git history before publishing.

## Notes

- The API currently has no authentication or authorization.
- The API currently has no request validation annotations.
- The endpoint spelling `delete-emplyee` is retained to preserve the existing API contract.
- The API uses a MySQL database named `Employee`.
