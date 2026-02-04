# Spring JWT Demo Project

## 📌 Overview
This is a Spring Boot application demonstrating JWT (JSON Web Token) based authentication using:
- Spring Security
- Spring Data JPA
- MySQL Database
- Maven
- Postman for API testing

---

## 🛠️ Technologies Used
- Java 21
- Spring Boot 3.2.5
- Spring Security
- JWT (jjwt)
- MySQL
- Maven
- Postman

---

## 📂 Project Structure

```
Spring-JWT-DEMO
│
├── pom.xml
├── README.md
│
├── src
│   └── main
│       ├── java
│       │   └── com
│       │       └── jwt
│       │           ├── JwtBasicApplication.java
│       │           ├── controller
│       │           │   └── AuthController.java
│       │           ├── service
│       │           │   └── JwtService.java
│       │           ├── repository
│       │           │   └── UserRepository.java
│       │           ├── entity
│       │           │   └── User.java
│       │           ├── dto
│       │           │   └── LoginRequest.java
│       │           └── config
│       │               └── SecurityConfig.java
│       └── resources
│           └── application.properties
│
└── target
```

---

## ⚙️ Configuration (MySQL)

Create database in MySQL Workbench:

```sql
CREATE DATABASE jwt_db;
```

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/jwt_db
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

server.port=8080
```

---

## 🔐 API Endpoints

### ✅ Register User
```
POST http://localhost:8080/auth/register
```

Request Body:
```json
{
  "username": "jatin",
  "password": "12345"
}
```

---

### ✅ Login User (Generate JWT)
```
POST http://localhost:8080/auth/login
```

Request Body:
```json
{
  "username": "jatin",
  "password": "12345"
}
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

---

## 🚀 How to Run

1. Clone project
2. Open in IntelliJ IDEA
3. Configure MySQL database
4. Run `JwtBasicApplication.java`
5. Test APIs using Postman

---

## 🧠 Key Concepts
- Service Layer for business logic
- Controller Layer for REST APIs
- Repository Layer for DB operations
- JWT Token generation and validation
- Spring Security filter chain

---

## ⚠️ Common Error Fix

### WeakKeyException (JWT Secret too short)

Use minimum 256-bit secret key:

```java
private static final String SECRET_KEY = "your_very_long_secret_key_which_is_more_than_32_characters";
```

---

## 👨‍💻 Author
Jatin Kumar Chhabra

---
