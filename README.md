
# E-Commerce REST API

A backend E-Commerce REST API built using Java, Spring Boot, Spring Security, JWT Authentication and MySQL.

## Technologies Used

- Java 25
- Spring Boot 4.2.1
- Spring Security
- JWT Authentication
- Spring Data JPA
- Hibernate
- MySQL 8
- Maven
- Swagger / OpenAPI
- Postman

## Features

- User Registration and Login
- JWT-based Authentication and Authorization
- Product Management (CRUD)
- Category Management
- Shopping Cart Management
- Order Placement and Cancellation
- Address Management
- Admin Management
- Global Exception Handling
- Input Validation
- Swagger API Documentation

## Project Structure

```text
com.ecommerce.demo
├── address
├── admin
├── cart
├── category
├── controller
├── dto
├── entity
├── exception
├── mapper
├── order
├── repository
├── security
├── service
└── user
```

## Database Setup

1. Install MySQL 8.
2. Create a database:

```sql
CREATE DATABASE ecommerce_db;
```

3. Copy `src/main/resources/application-example.properties` to `application.properties`.
4. Add your MySQL password and a secure Base64 JWT secret.
5. Run the application.

## Run the Project

Open the project in IntelliJ IDEA and run:

`DemoApplication.java`

The backend runs at:

`http://localhost:8080`

## API Documentation

Swagger UI:

`http://localhost:8080/swagger-ui/index.html`

OpenAPI JSON:

`http://localhost:8080/v3/api-docs`

## Future Improvements

- Payment Gateway Integration
- Product Image Upload
- Product Search and Filtering
- Pagination and Sorting
- Automated Unit and Integration Tests
- Docker Deployment

## Author

**Jai Singh Yadav**

GitHub: [Jaisingh12yadav](https://github.com/Jaisingh12yadav)

LinkedIn: [Jai Singh Yadav](https://www.linkedin.com/in/jai-singh-yadav-428351382/)
