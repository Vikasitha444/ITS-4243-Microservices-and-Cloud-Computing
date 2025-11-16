# Student Management REST API 🎓

A comprehensive REST API for managing student records built with **Spring Boot 3**, **Spring Data JPA**, and **MySQL**.

## 📋 Table of Contents
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [API Endpoints](#api-endpoints)
- [Testing](#testing)
- [Project Structure](#project-structure)
- [Validation Rules](#validation-rules)
- [HTTP Status Codes](#http-status-codes)

---

## ✨ Features

✅ **CRUD Operations** - Create, Read, Update, Delete students  
✅ **Input Validation** - Email format, age restrictions, required fields  
✅ **Service Layer Pattern** - Clean separation of concerns  
✅ **Global Exception Handling** - Centralized error management  
✅ **Proper HTTP Status Codes** - 200, 201, 204, 400, 404, 500  
✅ **MySQL Database** - Persistent data storage  
✅ **Swagger UI** - Interactive API documentation  
✅ **RESTful Design** - Standard REST principles

---

## 🛠 Technologies Used

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **MySQL 8.0+**
- **Hibernate**
- **Lombok**
- **SpringDoc OpenAPI (Swagger)**
- **Maven**

---

## 📦 Prerequisites

Before running this project, make sure you have:

1. **Java Development Kit (JDK) 17+**
   ```bash
   java -version
   ```

2. **Maven 3.6+**
   ```bash
   mvn -version
   ```

3. **MySQL Server 8.0+**
   - Running on `localhost:3306`
   - Username: `root`
   - Password: Configure in `application.properties`

4. **Postman** (Optional - for API testing)

5. **Git** (Optional - for version control)

---

## 🚀 Installation & Setup

### Step 1: Clone or Download the Project

```bash
git clone <repository-url>
cd student-management-api
```

Or simply extract the ZIP file.

### Step 2: Configure MySQL Database

1. **Start MySQL Server**

2. **Create Database**
   ```sql
   CREATE DATABASE student_management_db;
   ```

   Or run the provided SQL script:
   ```bash
   mysql -u root -p < database.sql
   ```

3. **Update Database Credentials**

   Open `src/main/resources/application.properties` and update:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=your_password_here
   ```

### Step 3: Build the Project

```bash
mvn clean install
```

### Step 4: Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:
```bash
java -jar target/student-management-api-1.0.0.jar
```

### Step 5: Verify Application is Running

You should see:
```
===========================================
Student Management API Started Successfully!
===========================================
API Base URL: http://localhost:8080/api/students
Swagger UI: http://localhost:8080/swagger-ui.html
===========================================
```

---

## 📡 API Endpoints

### Base URL
```
http://localhost:8080/api/students
```

### Endpoints

| Method | Endpoint | Description | Status Code |
|--------|----------|-------------|-------------|
| POST | `/api/students` | Create a new student | 201 Created |
| GET | `/api/students` | Get all students | 200 OK |
| GET | `/api/students/{id}` | Get student by ID | 200 OK / 404 Not Found |
| PUT | `/api/students/{id}` | Update student | 200 OK / 404 Not Found |
| DELETE | `/api/students/{id}` | Delete student | 204 No Content / 404 Not Found |

### Sample Request & Response

#### 1. Create Student (POST)

**Request:**
```http
POST http://localhost:8080/api/students
Content-Type: application/json

{
  "name": "Janith Perera",
  "email": "janith@example.com",
  "course": "HND Cyber Security",
  "age": 23
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "name": "Janith Perera",
  "email": "janith@example.com",
  "course": "HND Cyber Security",
  "age": 23
}
```

#### 2. Get All Students (GET)

**Request:**
```http
GET http://localhost:8080/api/students
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "name": "Janith Perera",
    "email": "janith@example.com",
    "course": "HND Cyber Security",
    "age": 23
  },
  {
    "id": 2,
    "name": "Kasun Silva",
    "email": "kasun@example.com",
    "course": "HND Software Engineering",
    "age": 22
  }
]
```

#### 3. Get Student by ID (GET)

**Request:**
```http
GET http://localhost:8080/api/students/1
```

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "Janith Perera",
  "email": "janith@example.com",
  "course": "HND Cyber Security",
  "age": 23
}
```

**Error Response (404 Not Found):**
```json
{
  "timestamp": "2025-11-12T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Student not found with id: 99",
  "path": "/api/students/99"
}
```

#### 4. Update Student (PUT)

**Request:**
```http
PUT http://localhost:8080/api/students/1
Content-Type: application/json

{
  "name": "Janith Silva",
  "email": "janith.silva@example.com",
  "course": "HND Software Engineering",
  "age": 24
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "Janith Silva",
  "email": "janith.silva@example.com",
  "course": "HND Software Engineering",
  "age": 24
}
```

#### 5. Delete Student (DELETE)

**Request:**
```http
DELETE http://localhost:8080/api/students/1
```

**Response:**
```
204 No Content (Empty body)
```

---

## 🧪 Testing

### Option 1: Swagger UI (Recommended)

1. Open your browser
2. Navigate to: `http://localhost:8080/swagger-ui.html`
3. Test all endpoints interactively

### Option 2: Postman

1. Import the collection: `Student_Management_API.postman_collection.json`
2. Run the requests

### Option 3: cURL Commands

**Create Student:**
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Janith Perera",
    "email": "janith@example.com",
    "course": "HND Cyber Security",
    "age": 23
  }'
```

**Get All Students:**
```bash
curl http://localhost:8080/api/students
```

**Get Student by ID:**
```bash
curl http://localhost:8080/api/students/1
```

**Update Student:**
```bash
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Janith Silva",
    "email": "janith.silva@example.com",
    "course": "HND Software Engineering",
    "age": 24
  }'
```

**Delete Student:**
```bash
curl -X DELETE http://localhost:8080/api/students/1
```

---

## 📁 Project Structure

```
student-management-api/
│
├── src/
│   ├── main/
│   │   ├── java/com/janith/studentmanagement/
│   │   │   ├── controller/         # REST Controllers
│   │   │   │   └── StudentController.java
│   │   │   ├── service/            # Business Logic
│   │   │   │   ├── StudentService.java
│   │   │   │   └── StudentServiceImpl.java
│   │   │   ├── repository/         # Data Access Layer
│   │   │   │   └── StudentRepository.java
│   │   │   ├── entity/             # JPA Entities
│   │   │   │   └── Student.java
│   │   │   ├── dto/                # Data Transfer Objects
│   │   │   │   └── StudentDTO.java
│   │   │   ├── exception/          # Exception Handling
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   ├── StudentNotFoundException.java
│   │   │   │   ├── DuplicateEmailException.java
│   │   │   │   └── ErrorResponse.java
│   │   │   └── StudentManagementApplication.java  # Main Class
│   │   │
│   │   └── resources/
│   │       └── application.properties  # Configuration
│   │
│   └── test/                       # Unit Tests
│
├── database.sql                    # Database Setup Script
├── Student_Management_API.postman_collection.json  # Postman Tests
├── pom.xml                         # Maven Dependencies
└── README.md                       # This file
```

---

## ✅ Validation Rules

| Field | Rules |
|-------|-------|
| **Name** | - Required (Not blank)<br>- Length: 2-100 characters |
| **Email** | - Required (Not blank)<br>- Must be valid email format<br>- Must be unique |
| **Course** | - Required (Not blank)<br>- Length: 2-100 characters |
| **Age** | - Required (Not null)<br>- Minimum: 18<br>- Maximum: 100 |

### Validation Error Response Example

**Request with Invalid Data:**
```json
{
  "name": "A",
  "email": "invalid-email",
  "course": "",
  "age": 15
}
```

**Response (400 Bad Request):**
```json
{
  "timestamp": "2025-11-12T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "Input validation failed",
  "path": "/api/students",
  "validationErrors": {
    "name": "Name must be between 2 and 100 characters",
    "email": "Email should be valid",
    "course": "Course is required",
    "age": "Age must be at least 18"
  }
}
```

---

## 📊 HTTP Status Codes

| Status Code | Description | When Used |
|-------------|-------------|-----------|
| **200 OK** | Success | GET, PUT operations |
| **201 Created** | Resource created | POST (Create student) |
| **204 No Content** | Success, no body | DELETE operation |
| **400 Bad Request** | Validation failed | Invalid input data |
| **404 Not Found** | Resource not found | Student ID doesn't exist |
| **500 Internal Server Error** | Server error | Unexpected errors |

---

## 🔧 Configuration

### application.properties

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/student_management_db
spring.datasource.username=root
spring.datasource.password=your_password

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Swagger
springdoc.swagger-ui.path=/swagger-ui.html
```

### Database Configuration Options

- **ddl-auto=update**: Updates schema automatically
- **ddl-auto=create**: Recreates schema on startup (⚠️ Data loss)
- **ddl-auto=validate**: Only validates schema
- **ddl-auto=none**: No schema management

---

## 🐛 Troubleshooting

### Issue: Application won't start

**Solution:**
1. Check if MySQL is running
2. Verify database credentials in `application.properties`
3. Ensure port 8080 is not in use

### Issue: Connection refused to MySQL

**Solution:**
```sql
-- Check MySQL service
sudo systemctl status mysql

-- Start MySQL
sudo systemctl start mysql
```

### Issue: Table not found

**Solution:**
- Set `spring.jpa.hibernate.ddl-auto=update` in properties
- Or manually run `database.sql`

---

## 👨‍💻 Author

**Janith Perera**  
HND Cyber Security Student  
CIC (Colombo International Campus)

---

## 📝 License

This project is created for educational purposes as part of HND coursework.

---

## 🎯 Assignment Checklist

- ✅ Spring Boot 3+
- ✅ Spring Data JPA with MySQL
- ✅ Student Entity with required fields (id, name, email, course, age)
- ✅ Field validation (email format, not null, age > 18)
- ✅ Service Layer implementation
- ✅ No direct Controller → Repository calls
- ✅ Global Exception Handling
- ✅ Proper HTTP response codes (200, 201, 204, 400, 404, 500)
- ✅ Swagger documentation
- ✅ README.md with setup instructions
- ✅ Postman collection for testing

---

## 🚀 Quick Start Commands

```bash
# 1. Create database
mysql -u root -p < database.sql

# 2. Configure password in application.properties

# 3. Build and run
mvn clean install
mvn spring-boot:run

# 4. Test
# Open: http://localhost:8080/swagger-ui.html
```

---

**Happy Coding! 🎉**
