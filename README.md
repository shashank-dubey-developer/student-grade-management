# Student Grade Management System

A RESTful API built with **Java 17**, **Spring Boot 3**, and **MySQL** for managing student enrollment, grade entry, GPA calculation, and report generation.

---

## Tech Stack

| Layer       | Technology                  |
|-------------|-----------------------------|
| Language    | Java 17                     |
| Framework   | Spring Boot 3.2             |
| Database    | MySQL 8 (via XAMPP)         |
| ORM         | Spring Data JPA / Hibernate |
| Build Tool  | Maven                       |
| API Testing | Postman                     |

---

## Project Structure

```
src/main/java/com/grades/sgms/
├── controller/       # REST endpoints
├── service/          # Business logic
├── repository/       # Database access (JPA)
├── model/            # JPA entities
├── dto/              # Request/Response objects
└── exception/        # Custom exceptions + global handler
```

---

## Database Schema

```
students       → id, first_name, last_name, email, enrolled_at
courses        → id, name, course_code, description, credits
enrollments    → id, student_id, course_id, enrolled_at
grades         → id, enrollment_id, score, letter_grade, graded_at
```

---

## Setup

### Prerequisites
- Java 17+
- Maven
- XAMPP (MySQL running on port 3306)

### Steps

1. **Start XAMPP** and make sure MySQL is running
2. **Create the database** — open phpMyAdmin and run `schema.sql`, or let Hibernate auto-create it
3. **Update credentials** in `src/main/resources/application.properties` if your MySQL password is not empty
4. **Run the app**:
   ```bash
   mvn spring-boot:run
   ```
5. App starts at `http://localhost:8080`

---

## REST API Endpoints

### Students
| Method | Endpoint              | Description         |
|--------|-----------------------|---------------------|
| GET    | `/api/students`       | List all students   |
| GET    | `/api/students/{id}`  | Get student by ID   |
| POST   | `/api/students`       | Create student      |
| PUT    | `/api/students/{id}`  | Update student      |
| DELETE | `/api/students/{id}`  | Delete student      |

### Courses
| Method | Endpoint             | Description       |
|--------|----------------------|-------------------|
| GET    | `/api/courses`       | List all courses  |
| GET    | `/api/courses/{id}`  | Get course by ID  |
| POST   | `/api/courses`       | Create course     |
| PUT    | `/api/courses/{id}`  | Update course     |
| DELETE | `/api/courses/{id}`  | Delete course     |

### Enrollments
| Method | Endpoint                                        | Description              |
|--------|-------------------------------------------------|--------------------------|
| POST   | `/api/enrollments/student/{sId}/course/{cId}`   | Enroll student in course |
| GET    | `/api/enrollments/student/{studentId}`          | Get student's enrollments|
| GET    | `/api/enrollments/course/{courseId}`            | Get course enrollments   |
| DELETE | `/api/enrollments/{enrollmentId}`               | Unenroll student         |

### Grades
| Method | Endpoint                                  | Description            |
|--------|-------------------------------------------|------------------------|
| POST   | `/api/grades`                             | Add grade              |
| PUT    | `/api/grades/{gradeId}`                   | Update grade           |
| GET    | `/api/grades/enrollment/{enrollmentId}`   | Get grades by enrollment|
| GET    | `/api/grades/report/student/{studentId}`  | Get GPA report         |

---

## GPA Calculation

Weighted GPA: `sum(credits × gpaPoints) / sum(credits)`

| Score | Letter | GPA Points |
|-------|--------|------------|
| 90-100 | A | 4.0 |
| 80-89  | B | 3.0 |
| 70-79  | C | 2.0 |
| 60-69  | D | 1.0 |
| < 60   | F | 0.0 |

---

## Sample Postman Requests

**Create Student**
```json
POST /api/students
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com"
}
```

**Create Course**
```json
POST /api/courses
{
  "name": "Data Structures",
  "courseCode": "CS201",
  "description": "Arrays, trees, graphs",
  "credits": 3
}
```

**Add Grade**
```json
POST /api/grades
{
  "enrollmentId": 1,
  "score": 87.5
}
```

---

## Week 1 Notes

- Set up Spring Boot project with Maven and Java 17
- Designed DB schema: students, courses, enrollments, grades
- Implemented full CRUD for all entities
- Built GPA calculation with weighted credits
- Added global error handling and input validation
