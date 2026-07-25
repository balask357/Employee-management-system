# Employee Management System

A simple Spring Boot REST API for managing employee records — supports create, read, update, and delete operations, along with a dedicated endpoint to update an employee's phone number.

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven

## Features

- Add new employees
- Fetch employee by ID
- Fetch all employees
- Update employee details
- Update employee phone number
- Delete an employee

## API Endpoints

| Method | Endpoint                          | Description                    |
|--------|------------------------------------|---------------------------------|
| POST   | `/save`                           | Add a new employee              |
| GET    | `/get?id={id}`                    | Fetch employee by ID            |
| GET    | `/getAll`                         | Fetch all employees             |
| PUT    | `/update/{id}`                    | Update employee details         |
| PUT    | `/updatePhone/{id}/{phone}`       | Update employee phone number    |
| DELETE | `/delete/{id}`                    | Delete an employee by ID        |

## Getting Started

### Prerequisites

- Java 17+
- Maven
- MySQL Server running locally

### Setup

1. Clone the repository:
```bash
   git clone https://github.com/balask357/Employee-management-system.git
```

2. Create a MySQL database (or let the app create it automatically):
3. 3. Copy `application.properties.example` to `application.properties` inside `src/main/resources/` and fill in your own database credentials:
```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/springboot_empdb?createDatabaseIfNotExist=true
   spring.datasource.username=your_username
   spring.datasource.password=your_password
```

4. Run the application:
```bash
   ./mvnw spring-boot:run
```

5. The API will be available at:
6. http://localhost:8080


## Example Request

**Add an employee**

POST http://localhost:8080/save
Content-Type: application/json

{
"name": "John Doe",
"phone": 9876543210,
"role": "backend-eng",
"salary": 30000
}
