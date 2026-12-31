# 🏥 MaarkCare – Hospital Management System

![Java](https://img.shields.io/badge/Java-21%2B-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Powered-brightgreen)
![MySQL](https://img.shields.io/badge/Database-MySQL-blue)
![Maven](https://img.shields.io/badge/Build-Maven-red)
![License](https://img.shields.io/badge/License-Not%20Specified-lightgrey)

[![CI](https://github.com/mahtabmaark/MaarkCare/actions/workflows/ci.yml/badge.svg)](https://github.com/mahtabmaark/MaarkCare/actions/workflows/ci.yml)

MaarkCare is a role-based Hospital Management System developed using Java and Spring Boot. It helps patients, doctors, and administrators manage appointments, patient information, medical reports, and feedback through a web-based interface.

## ✨ Features

| Role | Features |
|---|---|
| Patient | Sign up, book and cancel appointments, download medical reports, and submit feedback |
| Doctor | Manage working hours, attend patients, create medical reports, and upload PDF/JPG/PNG files |
| Admin | Add and remove doctors, search patients, view reports, and manage feedback |

## 🛠 Technology Stack

**Backend**
- Java 21+
- Spring Boot
- Spring Security
- Spring MVC
- Bean Validation
- JdbcTemplate
- Spring Data JPA

**Frontend**
- Thymeleaf
- HTML5
- CSS3

**Database**
- MySQL 8

**Testing & Build**
- JUnit 5
- Mockito
- Maven
- GitHub Actions

## 🧱 Application Architecture

```mermaid
flowchart LR
    B[Browser] --> S[Spring Security]
    S --> C[Controllers]
    C --> V[Services]
    V --> R[Repositories]
    R --> D[(MySQL)]
    C --> T[Thymeleaf Views]
    T --> B
    C --> P[Patient Search Repository]
    P --> D
```

## 🚀 Getting Started

### Prerequisites

Make sure you have installed:

- JDK 21 or newer
- Apache Maven
- MySQL 8
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/mahtabmaark/MaarkCare.git
```

### 2. Open the Project

```bash
cd MaarkCare
```

### 3. Configure the Database

Create the required MySQL database and configure your database credentials using environment variables.

Set your database password:

```text
DB_PASSWORD=your_mysql_password
```

If administrator credentials are configurable through the application:

```text
ADMIN_PASSWORD=your_secure_admin_password
```

Do not commit real passwords or other sensitive credentials to GitHub.

### 4. Run the Application

```bash
mvn spring-boot:run
```

### 5. Open in Browser

```text
http://localhost:8081
```

## 🧪 Running Tests

Execute the following command:

```bash
mvn test
```

The project includes JUnit 5 and Mockito tests for application services and business logic.

## 🔒 Security Features

- BCrypt password hashing
- Spring Security authentication
- Role-based access control
- CSRF protection
- Server-side input validation
- Secure handling of uploaded medical reports

## 📁 Project Structure

```text
MaarkCare/
├── src/
│   ├── main/
│   │   ├── java/app/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   └── service/
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       ├── application.properties
│   │       └── schema.sql
│   └── test/
├── pom.xml
└── README.md
```

## 🔮 Future Enhancements

- REST API development
- Improved dashboard analytics
- Enhanced appointment scheduling
- Additional automated integration tests
- Deployment to a cloud platform

## 👨‍💻 Author

**Mahtab**

GitHub: [@mahtabmaark](https://github.com/mahtabmaark)

---

If you find this project useful, feel free to explore the repository and share your feedback.