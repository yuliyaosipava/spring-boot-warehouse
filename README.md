

# Warehouse Management System

A web-based warehouse management application developed with Java and Spring Boot. The system provides tools for managing products, monitoring stock levels, recording warehouse operations, and maintaining operation history.

The project was developed as a practical application to demonstrate Java backend development, database integration, MVC architecture, and web application security.

## Features

- **Product Management** — product catalog with names, descriptions, prices, article codes, categories, brands, and country of origin.
- **Stock Management** — monitoring product quantities in warehouse storage.
- **Goods Receipt** — recording incoming goods and increasing stock levels.
- **Goods Shipment** — recording outgoing goods and decreasing stock levels.
- **Inventory Management** — updating stock quantities based on inventory results.
- **Operation History** — tracking warehouse transactions and operation details.
- **User Management** — managing application users.
- **Authentication and Authorization** — access control based on user roles.
- **Data Validation** — validating input data and preventing invalid warehouse operations.

## Technology Stack

### Backend
- Java 17
- Spring Boot 4.0.3
- Spring MVC
- Spring Data JPA
- Hibernate ORM
- Spring Security
- Spring Boot Validation
- Spring Boot Actuator
- Spring Boot Cache

### Database
- MySQL
- MySQL Connector/J 8.3.0
- PostgreSQL JDBC Driver
- H2 Database

### Frontend
- Thymeleaf
- HTML5
- CSS3
- JavaScript
- Bootstrap 5.3.8
- Font Awesome 4.7.0

### Build and Testing
- Apache Maven
- Maven Wrapper
- JUnit 5
- Spring Boot Test
- Testcontainers
- MySQL Testcontainers
- JaCoCo

## Application Structure

The application follows the Spring MVC architecture.

```text
Controller
    |
    v
Service Layer
    |
    v
Repository Layer
    |
    v
Database
```

- **Controllers** handle HTTP requests and coordinate application functionality.
- **Services** implement business logic and warehouse operation rules.
- **Repositories** provide database access through Spring Data JPA.
- **Entities** represent application data and database relationships.
- **Thymeleaf Templates** render the web interface.

## Database

The application uses a MySQL relational database.

Main database tables:

| Table | Description |
|---|---|
| `roles` | User roles |
| `users` | Application users |
| `warehouses` | Warehouse information |
| `products` | Product catalog |
| `stocks` | Product quantities in warehouses |
| `stock_operations` | Warehouse operation records |
| `operation_items` | Details of individual operation items |

## Getting Started

### Prerequisites

Make sure the following software is installed:

- Java 17
- MySQL Server
- Git
- Maven (optional, since the project includes Maven Wrapper)

### Clone the Repository

```bash
git clone YOUR_REPOSITORY_URL
cd sklad
```

Replace `YOUR_REPOSITORY_URL` with the actual GitHub repository URL.

### Configure the Database

Create a MySQL database:

```sql
CREATE DATABASE warehouse;
```

Configure the database connection in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/warehouse?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

spring.sql.init.mode=never
```

Use your own MySQL credentials. For production environments, credentials should be stored in environment variables or a secure configuration rather than committed to the repository.

The database schema must be created before running the application.

### Build the Application

```bash
./mvnw clean compile
```

On Windows Command Prompt:

```cmd
mvnw.cmd clean compile
```

### Run the Application

```bash
./mvnw spring-boot:run
```

On Windows Command Prompt:

```cmd
mvnw.cmd spring-boot:run
```

After startup, open:

[http://localhost:8080](http://localhost:8080)

## Testing

Run the test suite:

```bash
./mvnw test
```

Run the application build:

```bash
./mvnw clean package
```

## Project Goals

This project demonstrates practical experience with:

- Java application development
- Spring Boot and Spring MVC
- Object-relational mapping with JPA and Hibernate
- Relational database design
- CRUD operations
- Business logic implementation
- Authentication and role-based authorization
- Server-side web development with Thymeleaf
- Maven-based project management
- Application debugging and testing

## Author

Java Developer Portfolio Project

