# 🏥 MaarkCare: Hospital Management System

![CI](https://github.com/mahtabmaark/MaarkCare/actions/workflows/ci.yml/badge.svg)

A role-based web application where patients, doctors and admins manage appointments and medical reports.

## ✨ Features

| Role | What they can do |
|---|---|
| Patient | Sign up, book and cancel appointments, download reports, send feedback |
| Doctor | Set working hours, attend patients, write reports, upload PDF/JPG/PNG |
| Admin | Add and remove doctors, search patients, view reports and feedback |

## 🛠 Tech Stack

- Java 21, Spring Boot, Spring Security, Bean Validation
- Thymeleaf, HTML, CSS
- MySQL 8, JdbcTemplate, Spring Data JPA (patient search and pagination)
- JUnit 5, Mockito, Maven, GitHub Actions

## 🧱 Architecture

```mermaid
flowchart LR
  B[Browser] --> S[Spring Security] --> C[Controllers]
  C --> V[Services] --> R[Repositories] --> D[(MySQL)]
  C --> T[Thymeleaf Views] --> B
  C --> P[Patient Search Repository] --> D
```

## 🚀 Getting Started

**Prerequisites:** JDK 21 or newer, Maven, MySQL 8

1. Clone the repository: `git clone https://github.com/mahtabmaark/MaarkCare.git`
2. Set the environment variable `DB_PASSWORD` to your MySQL `root` password.
3. Run `mvn spring-boot:run`
4. Open http://localhost:8081

**First login:** `admin@hospital.local` / `admin123`. Change this password after logging in. You can also set `ADMIN_PASSWORD` before the first run.

## ✅ Tests

Run `mvn test`. Unit tests cover booking rules, report upload checks and user management.

## 🔒 Security

BCrypt password hashing, CSRF protection, role-based access control and server-side validation on signup and doctor forms.
