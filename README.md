📚 Bookstore Management System REST API

A secure and production-ready REST API built using **Spring Boot**, implementing JWT authentication, role-based authorization, pagination, validation, DTO mapping, and global exception handling.

---

## 🚀 Tech Stack

* **Java 17**
* **Spring Boot 3**
* **Spring Security (JWT)**
* **Spring Data JPA**
* **Hibernate**
* **MySQL**
* **Maven**
* **Swagger (OpenAPI)**
* **BCrypt Password Encoding**

---

 🔐 Features

 🔑 Authentication & Authorization

* User Registration
* User Login (JWT-based authentication)
* Password encryption using BCrypt
* Role-based access control (ADMIN / CUSTOMER)
* Stateless session management

---

 📘 Book Management

* Add Book (ADMIN only)
* Update Book (ADMIN only)
* Delete Book (ADMIN only)
* Get All Books (Public)
* Get Book by ID
* Pagination support
* Input validation
* DTO-based clean API responses

---

 🛒 Order Management

* Place Order (CUSTOMER only)
* Automatic stock reduction
* Prevent order if stock unavailable
* View My Orders (CUSTOMER)
* View All Orders with Pagination (ADMIN)
* Update Order Status (ADMIN)
* DTO mapping for secure responses

---

 ⚙️ Advanced Features

* Global Exception Handling
* Custom error response format
* Validation using `@Valid`
* Enum stored safely using `EnumType.STRING`
* Swagger API Documentation
* Clean layered architecture

---

 🏗️ Project Architecture

```
com.example.demo
│
├── controller
├── service
├── repository
├── entity
├── dto
├── security
├── config
└── exception
```

Architecture follows proper separation of concerns:

* Controller → Request handling
* Service → Business logic
* Repository → Database operations
* DTO → Clean API responses
* Security → JWT & role management
* Exception → Centralized error handling

---

 📖 API Documentation (Swagger)

After running the application:

```
http://localhost:8080/swagger-ui/index.html
```

Swagger provides interactive API testing.

---

 🔧 How to Run the Project

 1️⃣ Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/bookstore-management-system.git
cd bookstore-management-system
```

---

 2️⃣ Configure Database

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bookstore_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
```

---

 3️⃣ Build and Run

```bash
mvn clean install
mvn spring-boot:run
```

Application runs on:

```
http://localhost:8080
```

---

 🔐 Authentication Flow

1. Register user
2. Login user → Receive JWT token
3. Add token in Authorization header:

```
Authorization: Bearer <your_token>
```

---

 🧪 Sample API Flow

 🟢 ADMIN

* Login
* Add Book
* Update Book
* Delete Book
* View All Orders
* Update Order Status

 🔵 CUSTOMER

* Register
* Login
* View Books
* Place Order
* View My Orders

---

 🧾 Sample JSON – Create Book (ADMIN)

```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "price": 499.0,
  "stockQuantity": 10
}
```

---

 🛒 Sample JSON – Place Order (CUSTOMER)

```json
{
  "bookId": 1,
  "quantity": 2
}
```

---

 ❗ Error Response Format

```json
{
  "timestamp": "2026-02-19T12:30:22",
  "status": 404,
  "error": "Not Found",
  "message": "Book not found with id: 99"
}
```

---

 🧠 Key Concepts Implemented

* JWT Token Authentication
* Role-based Method Security (`@PreAuthorize`)
* DTO pattern
* Pagination using `PageRequest`
* Validation using `jakarta.validation`
* Global Exception Handling (`@RestControllerAdvice`)
* Secure password storage (BCrypt)

---

 🎯 Learning Outcome

This project demonstrates:

* Secure REST API design
* Clean layered architecture
* Real-world backend development practices
* Production-level error handling
* Role-based authorization
* API documentation using Swagger

---

 👨‍💻 Author

**Arnav Kumar**
MCA Student
Backend Developer (Java & Spring Boot)

---
