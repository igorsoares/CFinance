<div align="center">

[![Java](https://img.shields.io/badge/Java-21-blue)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.3-green)](https://spring.io/projects/spring-boot)

</div>

# CFinance

Financial Control System Built with Java

# Description

CFinance is a backend application designed to help manage financial data such as expenses and income, following modern backend architecture and best practices.

# Prerequisites
   - Docker and Docker Compose
   - Java 21 (for local development)
   - Maven 

# Technologies

This application uses the following technologies:

- Java 21
- Spring Boot framework
    - Spring Security
    - JPA / Hibernate
    - Flyway (Database migrations)
    - Swagger / OpenAPI (API Documentation)
- JUnit & Mockito (Testing)
- PostgreSQL 
- Docker & Docker Compose
- Maven

# Structure

This API is built following Clean Architecture principles, which isolates the business model (usecases) to the external framework / dependencies.

<img width="772" height="567" alt="clean architecture design" src="https://github.com/user-attachments/assets/d8418283-40ce-4f41-aece-8e1c53b47514" />



# Main endpoints

Below are the main endpoints, but you may check at [api documentation section](#api-documentation)

| Method | Endpoint           | 
|--------|--------------------|
| POST   | [/api/auth/register](#register)
| POST   | [/api/auth/login](#login)                    |  
| GET   | [/api/payment-method](#payment-methods)                    |  
| POST   | [/api/transaction](#create-an-expense-transaction)                    |  

## Register

Perform a new user register

```bash
curl -X 'POST' \
  'http://localhost:1234/api/auth/register' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{
  "username": "kbill",
  "password": "V6w426M42s96"
}'
```



## Login 

Login endpoint. On success, it returns a JWT token

```bash
curl -X 'POST' \
  'http://localhost:1234/api/auth/login' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{
  "username": "kbill",
  "password": "V6w426M42s96"
}'
```

## Payment methods

List all payment methods available 

```bash
curl -X 'GET' \
  'http://localhost:1234/api/payment-method' \
  -H 'accept: */*' \
  -H 'Authorization: Bearer <YOUR_JWT_TOKEN>'
```

## Create an expense transaction

Create an expense transaction paid in cash. __Attention to 'installment' flag__

```bash
curl -X 'POST' \
  'http://localhost:1234/api/transaction' \
  -H 'accept: */*' \
  -H 'Authorization: Bearer <YOUR_JWT_TOKEN> ' \
  -H 'Content-Type: application/json' \
  -d '{
  "description": "Keyboard",
  "valueTransaction": 60.00,
  "type": "EXPENSE",
  "category": 1,
  "transactionDate": "2025-12-20T09:00:00",
  "paymentMethodId": 3,
  "installmentNumber": 0,
  "totalInstallment": 0,
  "creditCardId": null,
  "observations": "Mechanical Keyboard",
  "installment": false
}'
```

You can also create an income transaction:

```bash
curl -X 'POST' \
  'http://localhost:1234/api/transaction' \
  -H 'accept: */*' \
  -H 'Authorization: Bearer <YOUR_JWT_TOKEN>' \
  -H 'Content-Type: application/json' \
  -d '{
  "description": "Salary",
  "valueTransaction": 7000.00,
  "type": "INCOME",
  "category": 1,
  "transactionDate": "2025-12-20T09:00:00",
  "paymentMethodId": 3,
  "installmentNumber": 0,
  "totalInstallment": 0,
  "creditCardId": null,
  "observations": "Monthly salary",
  "installment": false
}'
```




# Installation

1. Clone the repository:

```bash
git clone https://github.com/igorsoares/CFinance.git
```

2. Enter the project folder

```bash
cd CFinance
```

3. Run docker-compose command

````bash
docker-compose up -d
````

The application will start along with its required dependencies (e.g., PostgreSQL).

# Api Documentation

Once the application is running, you can access the Swagger UI at:

```
http://localhost:1234/swagger-ui/index.html
```

# Tests

To run the tests:

If you have the maven installed:
```bash
mvn test
```

If don't:

```bash
chmod +x ./mvnw && ./mvnw test
```

# Contributing

To maintain the code quality please follow these guidelines:

## Clean Architecture

This project follows Clean Architecture principles. Please ensure your contributions respect the separation of concerns:

- Entities/Domain: Business logic and domain models
- Use Cases: Application-specific business rules
- Interface Adapters: Controllers, presenters, and gateways
- Frameworks & Drivers: External frameworks, databases, and UI

## Unit Testing

All new feature and bug fixes __must include unit tests__. We use:

- JUnit 5 for test structure
- Mockito for mocking dependencies

## API Documentation

All endpoints must be documented using Swagger/OpenAPI annotations. Use @Operation to describe your endpoints clearly, example:

```java

@Operation(
    summary="Get user data",
    description="Retrieve user data such as username, categories and most spend category type"
)
@GetMapping
public ResponseEntity<UserDataResponse> getUserData(){
    // Your logic
    return ResponseEntity.ok().build();
};
```
