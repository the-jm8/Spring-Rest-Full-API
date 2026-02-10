# Task Management API - Testing Guide

## Overview
This document provides comprehensive testing instructions for the Task Management API. The API includes 8 endpoints for managing tasks and to-do lists.

---

## Sample Tasks (Pre-loaded in API)

The API initializes with 5 sample tasks:

| ID | Title | Priority | Completed | Due Date |
|---|---|---|---|---|
| 1 | Complete Project Report | HIGH | No | 2026-02-15 |
| 2 | Review Code Changes | MEDIUM | No | 2026-02-12 |
| 3 | Update Documentation | MEDIUM | Yes | 2026-02-10 |
| 4 | Schedule Meeting | LOW | No | 2026-02-13 |
| 5 | Bug Fixes | HIGH | Yes | 2026-02-11 |

---

## Testing Instructions by Endpoint

### 1. GET /api/tasks - Get All Tasks

**Test:**
```
GET http://localhost:8080/api/tasks
```
Expected: 200 OK with all 5 tasks

**Response Example:**
```json
[
  {
    "taskId": 1,
    "title": "Complete Project Report",
    "description": "Finish the quarterly project report and submit",
    "completed": false,
    "priority": "HIGH",
    "dueDate": "2026-02-15"
  },
  ...
]
```

---

### 2. GET /api/tasks/{taskId} - Get Task by ID

**Tests:**
- **Valid task ID:**
  ```
  GET http://localhost:8080/api/tasks/1
  ```
  Expected: 200 OK with Complete Project Report details

- **Valid task ID (another task):**
  ```
  GET http://localhost:8080/api/tasks/3
  ```
  Expected: 200 OK with Update Documentation details

- **Non-existent task ID:**
  ```
  GET http://localhost:8080/api/tasks/999
  ```
  Expected: 404 Not Found with error message

---

### 3. GET /api/tasks/status - Get Tasks by Completion Status

**Tests:**
- **Get incomplete tasks:**
  ```
  GET http://localhost:8080/api/tasks/status?completed=false
  ```
  Expected: 200 OK with 3 incomplete tasks (IDs: 1, 2, 4)

- **Get completed tasks:**
  ```
  GET http://localhost:8080/api/tasks/status?completed=true
  ```
  Expected: 200 OK with 2 completed tasks (IDs: 3, 5)

- **Verify completion status:**
  - Incomplete: Complete Project Report, Review Code Changes, Schedule Meeting
  - Completed: Update Documentation, Bug Fixes

---

### 4. GET /api/tasks/priority/{priority} - Get Tasks by Priority

**Tests:**
- **HIGH priority:**
  ```
  GET http://localhost:8080/api/tasks/priority/HIGH
  ```
  Expected: 200 OK with 2 tasks (Complete Project Report, Bug Fixes)

- **MEDIUM priority:**
  ```
  GET http://localhost:8080/api/tasks/priority/MEDIUM
  ```
  Expected: 200 OK with 2 tasks (Review Code Changes, Update Documentation)

- **LOW priority:**
  ```
  GET http://localhost:8080/api/tasks/priority/LOW
  ```
  Expected: 200 OK with 1 task (Schedule Meeting)

- **Case-insensitive search:**
  ```
  GET http://localhost:8080/api/tasks/priority/high
  ```
  Expected: 200 OK with HIGH priority tasks

- **Invalid priority:**
  ```
  GET http://localhost:8080/api/tasks/priority/URGENT
  ```
  Expected: 400 Bad Request - "Invalid priority. Must be: LOW, MEDIUM, or HIGH"

---

### 5. POST /api/tasks - Create New Task

**Test - Valid task:**
```
POST http://localhost:8080/api/tasks
Content-Type: application/json

{
  "title": "Deploy to Production",
  "description": "Deploy latest version to production server",
  "completed": false,
  "priority": "HIGH",
  "dueDate": "2026-02-16"
}
```
Expected: 201 Created with auto-generated ID (6)

**Test - Another valid task:**
```
POST http://localhost:8080/api/tasks
Content-Type: application/json

{
  "title": "Team Standup",
  "description": "Daily team standup meeting",
  "completed": false,
  "priority": "MEDIUM",
  "dueDate": "2026-02-11"
}
```
Expected: 201 Created with auto-generated ID (7)

**Test - Missing required field (title):**
```
POST http://localhost:8080/api/tasks
Content-Type: application/json

{
  "description": "Missing title",
  "completed": false,
  "priority": "HIGH",
  "dueDate": "2026-02-15"
}
```
Expected: 400 Bad Request - "Missing required fields: title, priority, dueDate"

**Test - Missing priority:**
```
POST http://localhost:8080/api/tasks
Content-Type: application/json

{
  "title": "Task Without Priority",
  "description": "Description",
  "completed": false,
  "dueDate": "2026-02-15"
}
```
Expected: 400 Bad Request

**Test - Invalid priority:**
```
POST http://localhost:8080/api/tasks
Content-Type: application/json

{
  "title": "Invalid Priority Task",
  "description": "Has invalid priority",
  "completed": false,
  "priority": "CRITICAL",
  "dueDate": "2026-02-15"
}
```
Expected: 400 Bad Request - "Invalid priority. Must be: LOW, MEDIUM, or HIGH"

**Test - Invalid date format:**
```
POST http://localhost:8080/api/tasks
Content-Type: application/json

{
  "title": "Bad Date Format",
  "description": "Has wrong date format",
  "completed": false,
  "priority": "HIGH",
  "dueDate": "15-02-2026"
}
```
Expected: 400 Bad Request - "Invalid date format. Must be: YYYY-MM-DD"

**Test - Missing due date:**
```
POST http://localhost:8080/api/tasks
Content-Type: application/json

{
  "title": "No Date Task",
  "description": "Description",
  "completed": false,
  "priority": "MEDIUM"
}
```
Expected: 400 Bad Request

---

### 6. PUT /api/tasks/{taskId} - Update Task

**Test - Update existing task:**
```
PUT http://localhost:8080/api/tasks/1
Content-Type: application/json

{
  "title": "Complete Project Report - Updated",
  "description": "Finish and submit the quarterly report with new sections",
  "completed": false,
  "priority": "MEDIUM",
  "dueDate": "2026-02-17"
}
```
Expected: 200 OK with updated task

**Test - Partial update:**
```
PUT http://localhost:8080/api/tasks/2
Content-Type: application/json

{
  "title": "Code Review - Complete",
  "priority": "LOW"
}
```
Expected: 200 OK with partially updated task

**Test - Update non-existent task:**
```
PUT http://localhost:8080/api/tasks/999
Content-Type: application/json

{
  "title": "Fake Task",
  "priority": "HIGH",
  "dueDate": "2026-02-20"
}
```
Expected: 404 Not Found - "Task not found with id: 999"

---

### 7. PATCH /api/tasks/{taskId}/complete - Mark Task as Completed

**Tests:**
- **Mark task as completed:**
  ```
  PATCH http://localhost:8080/api/tasks/1/complete
  ```
  Expected: 200 OK with task marked as completed (completed: true)

- **Mark another task as completed:**
  ```
  PATCH http://localhost:8080/api/tasks/2/complete
  ```
  Expected: 200 OK with updated task

- **Verify completion:**
  ```
  GET http://localhost:8080/api/tasks/status?completed=true
  ```
  Expected: Newly completed tasks should appear in results

- **Mark non-existent task as completed:**
  ```
  PATCH http://localhost:8080/api/tasks/999/complete
  ```
  Expected: 404 Not Found - "Task not found with id: 999"

---

### 8. DELETE /api/tasks/{taskId} - Delete Task

**Tests:**
- **Delete existing task:**
  ```
  DELETE http://localhost:8080/api/tasks/4
  ```
  Expected: 204 No Content

- **Verify deletion:**
  ```
  GET http://localhost:8080/api/tasks/4
  ```
  Expected: 404 Not Found (task no longer exists)

- **Delete non-existent task:**
  ```
  DELETE http://localhost:8080/api/tasks/999
  ```
  Expected: 404 Not Found

- **Delete and verify count:**
  ```
  DELETE http://localhost:8080/api/tasks/5
  GET http://localhost:8080/api/tasks
  ```
  Expected: Total tasks reduced by 1

---

## HTTP Status Code Coverage

✅ **2xx Success Codes:**
- `200 OK` - Successful GET, PUT, PATCH requests
- `201 Created` - Successful POST request
- `204 No Content` - Successful DELETE request

✅ **4xx Client Error Codes:**
- `400 Bad Request` - Invalid input, missing required fields, invalid priority/date format
- `404 Not Found` - Task doesn't exist

---

## Testing Summary

**Total Endpoints Tested:** 8
**Task Features:**
- ✅ Get all tasks
- ✅ Get task by ID
- ✅ Filter by completion status
- ✅ Filter by priority level
- ✅ Create new tasks
- ✅ Update task details
- ✅ Mark task as completed
- ✅ Delete tasks

**Sample Data:**
- ✅ 5 tasks with different priorities (HIGH, MEDIUM, LOW)
- ✅ Tasks with different completion statuses
- ✅ Tasks with various due dates

---

## Running the Application

1. Navigate to TaskAPI folder:
   ```
   cd C:\Users\user\OneDrive\Desktop\WebAssign\TaskAPI
   ```

2. Build the project:
   ```
   mvn clean install
   ```

3. Run the application:
   ```
   mvn spring-boot:run
   ```

4. The API will start at: `http://localhost:8080/api/tasks`

---

## API Base URL
```
http://localhost:8080/api/tasks
```

## Tools for Testing
- **Postman** - Import requests and test all endpoints
- **cURL** - Command-line testing
- **VS Code REST Client** - Inline HTTP client
- **Thunder Client** - VS Code extension
