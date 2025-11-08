# 🧑‍🎓 Student Management System (Spring Boot + H2)

![Java](https://img.shields.io/badge/Java-17%2B-blue.svg?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-brightgreen.svg?logo=springboot)
![Maven](https://img.shields.io/badge/Build-Maven-orange.svg?logo=apachemaven)
![Database](https://img.shields.io/badge/Database-H2-yellow.svg?logo=h2)
![License](https://img.shields.io/badge/License-MIT-lightgrey.svg)

---

A simple **Spring Boot REST API** for managing student records.  
This project demonstrates core backend concepts such as **CRUD operations**, **pagination**, **validation**, and **global exception handling** — all using an in-memory **H2 database**.

---

## ⚙️ Tech Stack

| Technology | Purpose |
|-------------|----------|
| **Java 17+** | Programming Language |
| **Spring Boot 3.5.7** | Backend Framework |
| **Spring Data JPA (Hibernate)** | ORM & Database Interaction |
| **H2 Database** | In-memory Database for Testing |
| **Lombok** | Reduces Boilerplate Code |
| **Validation API (`jakarta.validation`)** | Input Validation |
| **Maven** | Dependency Management |

---

## 🚀 Features

- ✅ Full CRUD operations (Create, Read, Update, Delete)
- ✅ Pagination & Sorting support
- ✅ Field-level validation (`@NotBlank`, `@Email`, `@Size`, etc.)
- ✅ Global exception handling using `@ControllerAdvice`
- ✅ Layered architecture (Controller → Service → Repository)
- ✅ Lightweight & fast with H2 in-memory database

---

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|-----------|-------------|
| `GET` | `/api/public/student` | Get all students (with pagination) |
| `GET` | `/api/public/student/{studentId}` | Get student by ID |
| `POST` | `/api/admin/student` | Add new student |
| `PUT` | `/api/admin/student/{studentId}` | Update student details |
| `DELETE` | `/api/admin/student/{studentId}` | Delete student by ID |

---

## 📦 Example JSON Request

### ➕ Add New Student
```json
{
  "name": "Md Asad",
  "email": "mdasad5396@gmail.com",
  "age": 23
}
```

### ⚠️ Example Validation Error
If no student has been added:
```json
{
  "message": "No student Added yet",
  "status": false
}
```

---

## 🧰 How to Run Locally

### 🪜 Prerequisites
- JDK **17+**
- **Maven** installed
- IDE (IntelliJ IDEA / VS Code / Eclipse)

### ▶️ Run Commands
```bash
# Clone the repository
git clone https://github.com/mdasad5396/student-management-system.git

# Navigate into the project
cd student-management-system

# Run the project
mvn spring-boot:run
```

After the app starts, visit:
```
http://localhost:8081/api/students
```

---

## 🗃️ H2 Database Console

You can access the in-memory database console at:
```
http://localhost:8081/h2-console
```

### 🔧 Default Configuration

| Property | Value |
|-----------|--------|
| **JDBC URL** | `jdbc:h2:mem:test` |
| **Username** | `sa` |
| **Password** | *(leave blank)* |

---

## 🧠 Project Structure

```bash
studentManagementSystem/
├── src/
│   ├── main/
│   │   ├── java/com/example/studentManagementSystem/
│   │   │   ├── config/                     # Configuration classes (CORS, etc.)
│   │   │   ├── controller/                 # REST Controllers
│   │   │   ├── exceptions/                 # Custom exceptions & global handlers
│   │   │   ├── model/                      # JPA Entities (Student, etc.)
│   │   │   ├── payload/                    # Request/Response DTOs
│   │   │   ├── repository/                 # JPA Repositories
│   │   │   ├── service/                    # Business Logic Layer
│   │   │   └── StudentManagementSystemApplication.java  # Main entry point
│   │   └── resources/
│   │       ├── static/                     # Static files (if any)
│   │       ├── templates/                  # Template files (if any)
│   │       └── application.properties      # App configuration
│   └── test/                               # Unit & Integration Tests
├── .gitignore
├── pom.xml
├── mvnw / mvnw.cmd
└── README.md
```

---

## ⚙️ Example `application.properties`

```properties
spring.application.name=studentManagementSystem
server.port=8081
spring.h2.console.enabled=true
spring.datasource.url=jdbc:h2:mem:test
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
```

---

## 🧩 Future Improvements

- [ ] Add **Swagger UI** for API documentation  
- [ ] Implement **search filters** (by name, age, email)  
- [ ] Connect to **MySQL / PostgreSQL** database  
- [ ] Add **JWT-based authentication**  
- [ ] Deploy on **Render / Railway**  

---

## 💡 Learning Highlights

This project demonstrates:
- REST API design using **Spring Boot**
- **Global Exception Handling** with `@ControllerAdvice`
- Input validation using `@Valid`
- Pagination with `Pageable`
- Using **H2 Database** for testing and rapid prototyping

---

## 👨‍💻 Author

**Md Asad**  
📧 [mdasad5396@gmail.com](mailto:mdasad5396@gmail.com)  
🔗 [GitHub Profile](https://github.com/mdasad5396)

---

## 📜 License

This project is licensed under the [MIT License](LICENSE).

---

⭐ **If you like this project, give it a star on GitHub!**
