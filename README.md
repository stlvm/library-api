# Library Management API

**Tech stack:** Java, Spring Boot, Spring Data JPA, PostgreSQL, Maven, JUnit  

A simple REST API to manage authors and their books. Supports CRUD operations for both entities. Integration tests are included for repositories and controllers.  

**Features:**  
- Create, Read, Update, Delete (CRUD) operations for Authors and Books  
- RESTful API endpoints  
- Integration testing for repositories and controllers  
- Secure and layered architecture (Controller → Service → Repository)  

**Prerequisites:**  
- Java 17+  
- PostgreSQL  
- Maven  

**Setup:**  
1. Clone the repository:  
```bash
git clone https://github.com/stlvm/library-api.git
```
2. Create PostgreSQL database: 
CREATE DATABASE librarydb;
3. Update application.properties with your database credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/librarydb
spring.datasource.username=your_user
spring.datasource.password=your_password
```
5. Build and run the project:
```bash
./mvnw spring-boot:run
```
Run integration tests:
```bash
./mvnw test
```
Endpoints Example:
GET /authors — list all authors
POST /books — create a new book
PUT /authors/{id} — full update author
PATCH /authors/{id} — partial update author
DELETE /books/{id} — delete book
