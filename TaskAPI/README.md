# Task Management API

A simple REST API for managing a to-do list. Built with Spring Boot, it lets you create tasks, mark them complete, filter by status or priority - all the basics for a task manager.

## Features

- Add new tasks
- Update task details
- Mark tasks as complete
- Filter by status (pending, in progress, done)
- Filter by priority (low, medium, high)
- Delete tasks
- List all tasks

## Requirements

- Java 21+
- Maven 3.6+

## Quick start

Build:

```bash
cd TaskAPI
mvn clean install
```

Run:

```bash
mvn spring-boot:run
```

API is at `http://localhost:8080`

## Project layout

Standard Spring Boot setup:

```
TaskAPI/
├── src/main/java/com/task/
│   ├── TaskApplication.java         # Entry point
│   ├── controller/
│   │   └── TaskController.java      # API endpoints
│   └── model/
│       └── Task.java                # Task object
├── src/main/resources/
│   └── application.properties      # Config
└── pom.xml                         # Dependencies
```

## Task structure

```
id           - Auto-generated task ID
title        - Task title
description  - More details about it
status       - "Pending", "In Progress", or "Completed"
priority     - "Low", "Medium", or "High"
dueDate      - When it's due (YYYY-MM-DD)
isCompleted  - Boolean flag (true/false)
```

## Endpoints

### Get all tasks
```
GET /api/tasks
```

### Get one task
```
GET /api/tasks/{id}
```

### Create a task
```
POST /api/tasks
Content-Type: application/json

{
  "title": "Write documentation",
  "description": "Document the REST API",
  "status": "In Progress",
  "priority": "High",
  "dueDate": "2024-03-20",
  "isCompleted": false
}
```

### Update a task
```
PUT /api/tasks/{id}
Content-Type: application/json

{
  "title": "Updated title",
  "description": "Updated description",
  "status": "Completed",
  "priority": "High",
  "dueDate": "2024-03-20",
  "isCompleted": true
}
```

### Delete a task
```
DELETE /api/tasks/{id}
```

### Get tasks by status
```
GET /api/tasks/status/completed
GET /api/tasks/status/pending
GET /api/tasks/status/in%20progress
```

### Get tasks by priority
```
GET /api/tasks/priority/high
GET /api/tasks/priority/medium
GET /api/tasks/priority/low
```

### Get all completed tasks
```
GET /api/tasks/completed
```

### Get all pending tasks
```
GET /api/tasks/pending
```

### Mark a task complete
```
PATCH /api/tasks/{id}/complete
```

## Examples

Add a high-priority task:
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Review code",
    "description": "Review pull requests",
    "status": "Pending",
    "priority": "High",
    "dueDate": "2024-03-15",
    "isCompleted": false
  }'
```

List all tasks:
```bash
curl http://localhost:8080/api/tasks
```

Get task #3:
```bash
curl http://localhost:8080/api/tasks/3
```

See all completed tasks:
```bash
curl http://localhost:8080/api/tasks/completed
```

Get high-priority items:
```bash
curl http://localhost:8080/api/tasks/priority/high
```

Update task #1:
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated task",
    "description": "New description",
    "status": "In Progress",
    "priority": "Medium",
    "dueDate": "2024-03-25",
    "isCompleted": false
  }'
```

Mark task #5 as complete:
```bash
curl -X PATCH http://localhost:8080/api/tasks/5/complete
```

Delete task #2:
```bash
curl -X DELETE http://localhost:8080/api/tasks/2
```

## Configuration

Runs on 8080 by default. To change it:

```properties
# application.properties
server.port=8081
```

## Testing

Use Postman, cURL, or JUnit. All work.

## Good to know

- Data is in-memory, disappears on restart
- Valid statuses: "Pending", "In Progress", "Completed"
- Valid priorities: "Low", "Medium", "High"
- Dates should be YYYY-MM-DD format
- The API returns 404 if a task doesn't exist
- 201 on create, 200 on success, 404 on not found

## Deploy

Create JAR:

```bash
mvn clean package
```

Run it:

```bash
java -jar target/task-api-1.0.0.jar
```

## Help

Check console output if something breaks. Make sure:
- Port 8080 is free
- Java 21 is installed
- Maven is available
- JSON is valid in requests

Look at the TaskController code if you get stuck.
