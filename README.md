# Employee Management REST API

This is a Spring Boot REST API for managing employee records. I built it as part of the Hewlett Packard Enterprise (HPE) Software Engineering Job Simulation on Forage.

The API can list employees, find an employee by ID, and add a new employee. It uses an in-memory list instead of a database, so it is simple to run and test.

## Tech stack

| Component | Version |
| --- | --- |
| Java | 17 or newer (tested with Java 25) |
| Spring Boot | 4.1.3 |
| Build tool | Maven |
| Testing | JUnit 5, Mockito, and Spring Boot Test |

The project includes the Maven wrapper, so Maven does not need to be installed separately.

## Project structure

```text
src/
├── main/java/com/example/demo/
│   ├── DemoApplication.java
│   ├── controller/
│   │   └── EmployeeController.java
│   ├── dao/
│   │   └── EmployeeDAO.java
│   └── model/
│       ├── Employee.java
│       └── Employees.java
├── main/resources/
│   └── application.properties
└── test/java/com/example/demo/
    ├── DemoApplicationTests.java
    └── controller/
        └── EmployeeControllerTest.java
```

The controller receives the DAO through constructor injection. The DAO is marked as a Spring `@Repository` and starts with three sample employees. The `Employees` class wraps the list returned by `GET /employees`.

```text
HTTP client → EmployeeController → EmployeeDAO → in-memory employee list
```

## Getting started

### Prerequisites

- JDK 17 or newer
- Java available on your `PATH`

### Run the application

```bash
./mvnw spring-boot:run
```

The application runs at `http://localhost:8080`.

### Run the tests

```bash
./mvnw test
```

### Build and run the JAR

```bash
./mvnw clean package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

## API endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Description | Response |
| --- | --- | --- | --- |
| `GET` | `/employees` | Returns all employees | `200 OK` |
| `GET` | `/employees/{id}` | Returns one employee | `200 OK` or `404 Not Found` |
| `POST` | `/employees` | Adds an employee | `201 Created` |

### Employee object

```json
{
  "id": 1,
  "firstName": "Prem",
  "lastName": "Tiwari",
  "email": "prem@gmail.com",
  "title": "swe1"
}
```

### Get all employees

```bash
curl http://localhost:8080/employees
```

The response is wrapped in an `employeeList` property:

```json
{
  "employeeList": [
    {
      "id": 1,
      "firstName": "Prem",
      "lastName": "Tiwari",
      "email": "prem@gmail.com",
      "title": "swe1"
    },
    {
      "id": 2,
      "firstName": "Vikash",
      "lastName": "Kumar",
      "email": "vikash@gmail.com",
      "title": "swe1"
    },
    {
      "id": 3,
      "firstName": "Ritesh",
      "lastName": "Ojha",
      "email": "ritesh@gmail.com",
      "title": "swe3"
    }
  ]
}
```

### Get one employee

```bash
curl -i http://localhost:8080/employees/1
```

If the ID does not exist, the API returns `404 Not Found` with an empty response body.

### Add an employee

The request body does not need an ID. The server assigns the next ID and returns a `Location` header for the new employee.

```bash
curl -i -X POST http://localhost:8080/employees \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Ann","lastName":"Lee","email":"ann@example.com","title":"swe2"}'
```

The response includes a location similar to:

```text
Location: http://localhost:8080/employees/4
```

## Tests

`EmployeeControllerTest` uses Mockito to test the controller with a mocked DAO. It checks that:

- an existing employee ID returns `200 OK`
- a missing ID returns `404 Not Found`
- a new employee receives the next ID and returns `201 Created` with a `Location` header

`DemoApplicationTests` checks that the Spring application context can start successfully.

## Current limitations

This project is meant to demonstrate a basic REST API, so it has a few limitations:

- Employee data is lost when the application restarts.
- New IDs are based on the current list size plus one.
- There is no validation for required fields or email format.
- The API currently supports listing, looking up, and creating employees, but not updating or deleting them.

## Acknowledgment

This project was built as part of the [Hewlett Packard Enterprise Software Engineering Job Simulation](https://www.theforage.com/) on Forage.
