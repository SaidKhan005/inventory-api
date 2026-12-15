# Inventory Management REST API

A Java backend project for managing products, inventory levels, and stock movements. Built as a practical Spring Boot backend engineering capstone.

## Status
Initial project setup completed. Backend development in progress.

## Technology Stack
- Java 21
- Spring Boot 4.2.0
- Maven
- Spring Web
- Spring Validation
- JUnit 5

## Prerequisites
- JDK 21
- Git
- IntelliJ IDEA or VS Code

## Running the Application

Clone the repository:

```bash
git clone <repository-url>
```

Navigate into the project directory and run:

```powershell
.\mvnw.cmd spring-boot:run
```

Application runs at:

`http://localhost:8080`

## Running Tests

```powershell
.\mvnw.cmd clean verify
```

## Project Goals
- Build REST APIs using Spring Boot.
- Integrate PostgreSQL using Spring Data JPA.
- Implement inventory and stock movement operations.
- Write automated tests using JUnit and Mockito.
- Implement CI/CD using GitHub Actions.
- Containerize the application using Docker.