# Student Registration API

A REST API for managing student registrations. Built with Spring Boot, it handles all the basics - register students, update their info, search for them, that kind of thing.

## What you can do

- Register new students
- Update student information
- Search for students (by name, email, major)
- List all students
- Get details on a specific student
- Delete student records

## You need

- Java 21+
- Maven 3.6+

Standard stuff.

## Getting it running

Build it:

```bash
cd StudentAPI
mvn clean install
```

Start it:

```bash
mvn spring-boot:run
```

It'll be available at `http://localhost:8080`

## Project structure

Nothing fancy:

```
StudentAPI/
├── src/main/java/com/student/
│   ├── StudentApplication.java       # Main entry point
│   ├── controller/
│   │   └── StudentController.java    # All routes
│   └── model/
│       └── Student.java              # Student object
├── src/main/resources/
│   └── application.properties       # Configuration
└── pom.xml                          # Dependencies
```

## A Student record

```
id              - Auto-generated student ID
firstName       - Their first name
lastName        - Their last name
email           - Email address
studentId       - Unique student number (like "STU-2024-001")
major           - What they're studying
enrollmentDate  - When they enrolled
```

## API routes

### List all students
```
GET /api/students
```

### Get one student
```
GET /api/students/{id}
```

### Register a new student
```
POST /api/students
Content-Type: application/json

{
  "firstName": "Jane",
  "lastName": "Smith",
  "email": "jane.smith@university.edu",
  "studentId": "STU-2024-042",
  "major": "Computer Science",
  "enrollmentDate": "2024-02-01"
}
```

### Update student info
```
PUT /api/students/{id}
Content-Type: application/json

{
  "firstName": "Jane",
  "lastName": "Smith",
  "email": "jane.smith@university.edu",
  "studentId": "STU-2024-042",
  "major": "Software Engineering",
  "enrollmentDate": "2024-02-01"
}
```

### Remove a student
```
DELETE /api/students/{id}
```

### Search by name
```
GET /api/students/search?name=Jane
```

### Get all students in a major
```
GET /api/students/major/Computer%20Science
```

### Find by email
```
GET /api/students/email/jane.smith@university.edu
```

## Quick examples

Register a student:
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@university.edu",
    "studentId": "STU-2024-001",
    "major": "Engineering",
    "enrollmentDate": "2024-01-15"
  }'
```

List everyone:
```bash
curl http://localhost:8080/api/students
```

Find student #5:
```bash
curl http://localhost:8080/api/students/5
```

Search for "John":
```bash
curl "http://localhost:8080/api/students/search?name=John"
```

Get all computer science majors:
```bash
curl http://localhost:8080/api/students/major/Computer%20Science
```

Update student #1:
```bash
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@university.edu",
    "studentId": "STU-2024-001",
    "major": "Computer Science",
    "enrollmentDate": "2024-01-15"
  }'
```

Delete student #1:
```bash
curl -X DELETE http://localhost:8080/api/students/1
```

## Configuration

Port 8080 by default. Change it in `application.properties`:

```properties
server.port=8081
```

## Testing

Use Postman or cURL. Either works fine.

## Important stuff

- All data is in-memory, goes away on restart
- Email format doesn't get validated strictly, so you can put anything
- Enrollment dates should be in YYYY-MM-DD format
- The API returns 404 if a student doesn't exist
- Student IDs should be unique, but the API doesn't enforce it

## Building for deployment

Create a JAR:

```bash
mvn clean package
```

Run it:

```bash
java -jar target/student-api-1.0.0.jar
```

## Having issues?

- Check the console output
- Make sure port 8080 isn't in use
- Verify Java 21 is installed
- Check that your JSON is valid
- Look at the StudentController code if you're stuck
