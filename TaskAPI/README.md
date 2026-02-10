# Task Management API

A simple yet comprehensive REST API for managing tasks and to-do lists.

## 📋 Project Overview

This is a Spring Boot application that provides a complete REST API for task management. It includes:
- Full CRUD operations (Create, Read, Update, Delete)
- Task filtering by status and priority
- Task completion marking
- Pre-loaded sample data
- Comprehensive error handling

## 🏗️ Project Structure

```
TaskAPI/
├── src/main/java/com/task/
│   ├── TaskApplication.java          # Main Spring Boot entry point
│   ├── controller/
│   │   └── TaskController.java       # REST API endpoints
│   └── model/
│       └── Task.java                 # Task entity model
├── src/main/resources/
│   └── application.properties        # Spring Boot configuration
├── pom.xml                           # Maven build configuration
├── TESTING_GUIDE.md                  # Comprehensive testing documentation
└── README.md                         # This file
```

## 📦 Dependencies

- **Spring Boot 3.2.0**
- **Java 21**
- **Spring Boot Starter Web** - REST API support
- **Lombok** - Automatic getters/setters
- **Maven** - Build automation

## 🛠️ Building and Running

### Prerequisites
- Java JDK 21 or higher
- Maven 3.6 or higher

### Build the Project
```bash
cd TaskAPI
mvn clean install
```

### Run the Application
```bash
mvn spring-boot:run
```

The API will start at: `http://localhost:8080/api/tasks`

## 📊 Data Model

### Task Class

```java
{
  "taskId": Long,          // Unique identifier
  "title": String,         // Task title
  "description": String,   // Task description
  "completed": boolean,    // Completion status
  "priority": String,      // "LOW", "MEDIUM", or "HIGH"
  "dueDate": String        // Date in YYYY-MM-DD format
}
```

## 🔌 API Endpoints

### 1. Get All Tasks
```
GET /api/tasks
```
Returns all tasks in the system.

**Response:** 200 OK - List of all tasks

---

### 2. Get Task by ID
```
GET /api/tasks/{taskId}
```
Returns a specific task by its ID.

**Path Parameters:**
- `taskId`: Task ID (e.g., 1)

**Response:** 
- 200 OK - Task object
- 404 Not Found - Task doesn't exist

---

### 3. Get Tasks by Status
```
GET /api/tasks/status?completed={true/false}
```
Returns tasks filtered by completion status.

**Query Parameters:**
- `completed`: true for completed tasks, false for incomplete

**Response:** 200 OK - List of matching tasks

**Examples:**
- `?completed=true` - Get completed tasks
- `?completed=false` - Get incomplete tasks

---

### 4. Get Tasks by Priority
```
GET /api/tasks/priority/{priority}
```
Returns tasks filtered by priority level.

**Path Parameters:**
- `priority`: Priority level (LOW, MEDIUM, HIGH) - case insensitive

**Response:**
- 200 OK - List of matching tasks
- 400 Bad Request - Invalid priority value

**Valid priorities:**
- LOW
- MEDIUM
- HIGH

---

### 5. Create New Task
```
POST /api/tasks
Content-Type: application/json

{
  "title": "Task Title",
  "description": "Task description",
  "completed": false,
  "priority": "MEDIUM",
  "dueDate": "2026-02-20"
}
```
Creates a new task in the system.

**Request Body:**
- `title`: Task title (required)
- `description`: Task description (optional)
- `completed`: Completion status (optional, default: false)
- `priority`: Priority level (required, must be LOW/MEDIUM/HIGH)
- `dueDate`: Due date in YYYY-MM-DD format (required)

**Response:**
- 201 Created - Created task with auto-generated ID
- 400 Bad Request - Invalid or missing fields

---

### 6. Update Task
```
PUT /api/tasks/{taskId}
Content-Type: application/json

{
  "title": "Updated Title",
  "description": "Updated description",
  "completed": false,
  "priority": "HIGH",
  "dueDate": "2026-02-25"
}
```
Updates an existing task's details.

**Path Parameters:**
- `taskId`: Task ID to update

**Request Body:** Complete or partial task object

**Response:**
- 200 OK - Updated task
- 404 Not Found - Task doesn't exist

---

### 7. Mark Task as Completed
```
PATCH /api/tasks/{taskId}/complete
```
Marks a task as completed.

**Path Parameters:**
- `taskId`: Task ID to mark as completed

**Response:**
- 200 OK - Updated task with completed=true
- 404 Not Found - Task doesn't exist

---

### 8. Delete Task
```
DELETE /api/tasks/{taskId}
```
Removes a task from the system.

**Path Parameters:**
- `taskId`: Task ID to delete

**Response:**
- 204 No Content - Successful deletion
- 404 Not Found - Task doesn't exist

---

## 📝 Sample Tasks (Pre-loaded)

The application initializes with 5 sample tasks:

| ID | Title | Priority | Status | Due Date |
|:--:|-------|----------|--------|----------|
| 1 | Complete Project Report | HIGH | Incomplete | 2026-02-15 |
| 2 | Review Code Changes | MEDIUM | Incomplete | 2026-02-12 |
| 3 | Update Documentation | MEDIUM | Completed | 2026-02-10 |
| 4 | Schedule Meeting | LOW | Incomplete | 2026-02-13 |
| 5 | Bug Fixes | HIGH | Completed | 2026-02-11 |

---

## ✅ Testing

Comprehensive testing guide available in `TESTING_GUIDE.md`.

**Test Coverage:**
- ✅ All 8 endpoints
- ✅ Status filtering (completed/incomplete)
- ✅ Priority filtering (LOW/MEDIUM/HIGH)
- ✅ Error handling (404, 400)
- ✅ CRUD operations
- ✅ Input validation

---

## 🔍 HTTP Status Codes Used

| Code | Status | Usage |
|------|--------|-------|
| 200 | OK | Successful GET, PUT, PATCH requests |
| 201 | Created | Successful POST request |
| 204 | No Content | Successful DELETE request |
| 400 | Bad Request | Invalid input, missing fields, invalid priority |
| 404 | Not Found | Task ID doesn't exist |

---

## 🚀 Example Requests (using cURL)

### Get all tasks
```bash
curl http://localhost:8080/api/tasks
```

### Get task by ID
```bash
curl http://localhost:8080/api/tasks/1
```

### Get incomplete tasks
```bash
curl "http://localhost:8080/api/tasks/status?completed=false"
```

### Get HIGH priority tasks
```bash
curl http://localhost:8080/api/tasks/priority/HIGH
```

### Create new task
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "New Task",
    "description": "Task description",
    "completed": false,
    "priority": "MEDIUM",
    "dueDate": "2026-02-20"
  }'
```

### Update task
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Title",
    "priority": "LOW",
    "dueDate": "2026-02-25"
  }'
```

### Mark task as completed
```bash
curl -X PATCH http://localhost:8080/api/tasks/1/complete
```

### Delete task
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

---

## 📚 Technology Stack

- **Framework:** Spring Boot 3.2.0
- **Language:** Java 21
- **Build Tool:** Maven
- **Database:** In-memory (ArrayList) - easily replaceable with JPA
- **Annotations:** Lombok for boilerplate reduction

---

## 🔧 Configuration

### application.properties

```properties
spring.application.name=Task API
server.port=8080
spring.application.description=Simple Task Management API
logging.level.com.task=DEBUG
```

Modify `server.port` to run on a different port if needed.

---

## 📖 Documentation Files

1. **README.md** - Project overview and API documentation (this file)
2. **TESTING_GUIDE.md** - Detailed testing instructions with examples
3. **pom.xml** - Maven dependencies and build configuration

---

## 🎓 How the API Works

1. **In-Memory Storage:** Tasks are stored in an ArrayList
2. **Auto-Increment IDs:** New tasks get auto-incremented IDs
3. **Status Filtering:** Filter tasks by completion status
4. **Priority Levels:** Tasks can be LOW, MEDIUM, or HIGH priority
5. **Date Format:** All dates must be in YYYY-MM-DD format
6. **Error Handling:** Appropriate HTTP status codes for all scenarios

---

## 🔄 Future Enhancements

- Database integration (SQL/NoSQL)
- User authentication
- Task categories/tags
- Recurring tasks
- Reminders/notifications
- Sorting options
- Pagination support
- Unit and integration tests

---

## 📞 Support

For issues or questions, refer to:
- TESTING_GUIDE.md for test examples
- Application logs for debugging
- Spring Boot documentation: https://spring.io/projects/spring-boot

---

**Last Updated:** February 2026
**Version:** 1.0.0
**Points:** Question 5 - Task Management API (15 Points)
