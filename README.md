# Grade Tracker API

A RESTful backend API for student grade management built with Spring Boot, Spring Security, and MySQL. Features JWT authentication, role-based access control, and full CRUD operations for users, courses, and grades.

## Overview

Grade Tracker provides a complete backend for academic grade management. Students can view their grades and stats. Instructors can manage courses and record grades. Admins have full access.

## Features

- **JWT Authentication** — stateless auth with Bearer tokens
- **Role-Based Access Control** — Student, Instructor, and Admin roles with endpoint-level permissions
- **Course Management** — full CRUD for courses with instructor assignment
- **Grade Tracking** — record grades by assignment type (Homework, Quiz, Midterm, Final, Project, Lab)
- **Student Analytics** — overall GPA, letter grade, per-course averages
- **Input Validation** — request validation with descriptive error responses
- **Global Exception Handling** — consistent error format across all endpoints

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Security | Spring Security + JWT (jjwt 0.12) |
| Database | MySQL + Spring Data JPA |
| Build | Maven |
| Validation | Jakarta Bean Validation |

## API Endpoints

### Auth
| Method | Endpoint | Description | Auth |
|---|---|---|---|
| POST | `/api/auth/register` | Register a new user | Public |
| POST | `/api/auth/login` | Login and get JWT token | Public |

### Courses
| Method | Endpoint | Description | Auth |
|---|---|---|---|
| GET | `/api/courses` | Get all courses | Any |
| GET | `/api/courses/{id}` | Get course by ID | Any |
| POST | `/api/courses` | Create a course | Instructor/Admin |
| PUT | `/api/courses/{id}` | Update a course | Instructor/Admin |
| DELETE | `/api/courses/{id}` | Delete a course | Instructor/Admin |

### Grades
| Method | Endpoint | Description | Auth |
|---|---|---|---|
| POST | `/api/grades` | Record a grade | Authenticated |
| PUT | `/api/grades/{id}` | Update a grade | Authenticated |
| DELETE | `/api/grades/{id}` | Delete a grade | Authenticated |
| GET | `/api/grades/student/{id}` | Get grades by student | Authenticated |
| GET | `/api/grades/course/{id}` | Get grades by course | Authenticated |
| GET | `/api/grades/student/{id}/stats` | Get student GPA stats | Authenticated |

## Setup

### Prerequisites
- Java 17+
- MySQL 8+
- Maven 3.6+

### Run Locally

1. Clone the repo
```bash
git clone https://github.com/Farrakhanbm/grade-tracker-api.git
cd grade-tracker-api
```

2. Configure database in `src/main/resources/application.properties`
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/gradetracker
spring.datasource.username=root
spring.datasource.password=yourpassword
```

3. Build and run
```bash
mvn spring-boot:run
```

API runs at `http://localhost:8080`

## Example Usage

### Register
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","password":"secret123","role":"STUDENT"}'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"john@example.com","password":"secret123"}'
```

### Add a Grade (with token)
```bash
curl -X POST http://localhost:8080/api/grades \
  -H "Authorization: Bearer <your-token>" \
  -H "Content-Type: application/json" \
  -d '{"studentId":1,"courseId":1,"assignment":"Midterm Exam","score":88,"maxScore":100,"type":"MIDTERM"}'
```

## Project Structure

```
src/main/java/com/gradetracker/
├── GradeTrackerApplication.java
├── controller/
│   ├── AuthController.java
│   ├── CourseController.java
│   └── GradeController.java
├── service/
│   ├── AuthService.java
│   ├── CourseService.java
│   └── GradeService.java
├── model/
│   ├── User.java
│   ├── Course.java
│   └── Grade.java
├── repository/
│   ├── UserRepository.java
│   ├── CourseRepository.java
│   └── GradeRepository.java
├── security/
│   ├── JwtUtil.java
│   ├── JwtAuthFilter.java
│   └── SecurityConfig.java
├── dto/
│   └── Dto.java
└── exception/
    ├── ApiException.java
    └── GlobalExceptionHandler.java
```

## Author

Farrakhan Muhammad — [github.com/Farrakhanbm](https://github.com/Farrakhanbm)
