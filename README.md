# Gradebook Java Application API

Simple Spring Boot API for managing students, courses, enrollments, and grades using SQLite.

## Tech

- Java 17
- Spring Boot
- SQLite via `org.xerial:sqlite-jdbc:3.49.1.0`
- Maven

## Prerequisites

- Java 17 or later
- Maven
- Optional: `curl` for manual testing

## Build & Run

From the project root directory:

```bash
mvn clean install
mvn spring-boot:run
```

Default port: `8080`

SQLite DB file is created at runtime as `school.db` in the working directory.

## API Endpoints

### POST /addStudent

Create a new student.

Request body:

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "studentId": "STU123"
}
```

Example:

```bash
curl -X POST http://localhost:8080/addStudent \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Doe","studentId":"STU123"}'
```

### POST /addCourse

Create a new course.

Request body:

```json
{
  "courseCode": "CS101",
  "title": "Introduction to Computer Science",
  "creditHours": 3
}
```

Example:

```bash
curl -X POST http://localhost:8080/addCourse \
  -H "Content-Type: application/json" \
  -d '{"courseCode":"CS101","title":"Introduction to Computer Science","creditHours":3}'
```

### POST /enrollStudentv2

Enroll a student in a course using query parameters:

```bash
curl -X POST "http://localhost:8080/enrollStudentv2?studentId=STU123&courseCode=CS101"
```

Note: wrap the URL in quotes so the shell does not interpret `&` as a background operator.

### POST /assignGrade

Assign a grade to a student for a course.

Example:

```bash
curl -X POST "http://localhost:8080/assignGrade?studentId=STU123&courseCode=CS101&grade=3.5"
```

### GET /findStudent

Find a student by ID.

Example:

```bash
curl -X GET "http://localhost:8080/findStudent?param=STU123"
```

### GET /findCourse

Find a course by course code.

Example:

```bash
curl -X GET "http://localhost:8080/findCourse?param=CS101"
```

### GET /calculateGPA

Calculate GPA for a student.

Example:

```bash
curl -X GET "http://localhost:8080/calculateGPA?studentId=STU123"
```

### GET /totalCreditHoursv2

Get total credit hours for a student.

Example:

```bash
curl -X GET "http://localhost:8080/totalCreditHoursv2?studentId=STU123"
```

## Notes

- Use query parameters for endpoints that accept `@RequestParam`.
- If a shell command uses `&`, wrap the full URL in quotes.
- Ensure the SQLite JDBC dependency is present in `pom.xml` and the Maven build succeeds.

## Troubleshooting

- `400 Bad Request` on `@RequestParam` endpoints often means the request is being sent with a JSON body instead of query parameters.
- Use `curl` with quoted URLs for multi-parameter requests.
- If Maven fails, run `mvn clean install` and inspect the terminal output for errors.// filepath: /Users/Sragvi/Downloads/Gradebook-Java-Application-Part-2-main/gradebook-rest/gradebook-restapi/README.md
# Gradebook REST API

Simple Spring Boot REST API for managing students, courses, enrollments, and grades using SQLite.

## Tech

- Java 17
- Spring Boot
- SQLite via `org.xerial:sqlite-jdbc:3.49.1.0`
- Maven

## Prerequisites

- Java 17 or later
- Maven
- Optional: `curl` for manual testing

## Build & Run

From the project root directory:

```bash
mvn clean install
mvn spring-boot:run
```

Default port: `8080`

SQLite DB file is created at runtime as `school.db` in the working directory.

## API Endpoints

### POST /addStudent

Create a new student.

Request body:

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "studentId": "STU123"
}
```

Example:

```bash
curl -X POST http://localhost:8080/addStudent \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Doe","studentId":"STU123"}'
```

### POST /addCourse

Create a new course.

Request body:

```json
{
  "courseCode": "CS101",
  "title": "Introduction to Computer Science",
  "creditHours": 3
}
```

Example:

```bash
curl -X POST http://localhost:8080/addCourse \
  -H "Content-Type: application/json" \
  -d '{"courseCode":"CS101","title":"Introduction to Computer Science","creditHours":3}'
```

### POST /enrollStudentv2

Enroll a student in a course using query parameters:

```bash
curl -X POST "http://localhost:8080/enrollStudentv2?studentId=STU123&courseCode=CS101"
```

Note: wrap the URL in quotes so the shell does not interpret `&` as a background operator.

### POST /assignGrade

Assign a grade to a student for a course.

Example:

```bash
curl -X POST "http://localhost:8080/assignGrade?studentId=STU123&courseCode=CS101&grade=3.5"
```

### GET /findStudent

Find a student by ID.

Example:

```bash
curl -X GET "http://localhost:8080/findStudent?param=STU123"
```

### GET /findCourse

Find a course by course code.

Example:

```bash
curl -X GET "http://localhost:8080/findCourse?param=CS101"
```

### GET /calculateGPA

Calculate GPA for a student.

Example:

```bash
curl -X GET "http://localhost:8080/calculateGPA?studentId=STU123"
```

### GET /totalCreditHoursv2

Get total credit hours for a student.

Example:

```bash
curl -X GET "http://localhost:8080/totalCreditHoursv2?studentId=STU123"
```

## Notes

- Use query parameters for endpoints that accept `@RequestParam`.
- If a shell command uses `&`, wrap the full URL in quotes.
- Ensure the SQLite JDBC dependency is present in `pom.xml` and the Maven build succeeds.

## Troubleshooting

- `400 Bad Request` on `@RequestParam` endpoints often means the request is being sent with a JSON body instead of query parameters.
- Use `curl` with quoted URLs for multi-parameter requests.
- If Maven fails, run `mvn clean install` and inspect the terminal output for errors.
