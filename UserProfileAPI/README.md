# User Profile Management API

A comprehensive REST API for managing user profiles with advanced search capabilities and consistent response wrapping.

## 📋 Project Overview

This is a Spring Boot application that provides a complete user profile management system with:
- Full CRUD operations (Create, Read, Update, Delete)
- Advanced search capabilities (by username, country, age range)
- User activation/deactivation
- Consistent API response wrapping with ApiResponse<T> generic wrapper
- Pre-loaded sample data with 10 diverse user profiles

## 🏗️ Project Structure

```
UserProfileAPI/
├── src/main/java/com/userprofile/
│   ├── UserProfileApplication.java          # Main Spring Boot entry point
│   ├── controller/
│   │   └── UserProfileController.java       # REST API endpoints
│   ├── model/
│   │   └── UserProfile.java                 # User profile entity
│   └── dto/
│       └── ApiResponse.java                 # Generic response wrapper
├── src/main/resources/
│   └── application.properties                # Spring Boot configuration
├── pom.xml                                  # Maven build configuration
├── TESTING_GUIDE.md                         # Comprehensive testing documentation
├── SOLUTION.md                              # Design & implementation details
├── README.md                                # This file
└── QUICKSTART.md                            # Quick start guide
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
cd UserProfileAPI
mvn clean install
```

### Run the Application
```bash
mvn spring-boot:run
```

The API will start at: `http://localhost:8080/api/users`

## 📊 Data Models

### UserProfile Class

```java
{
  "userId": Long,            // Unique identifier
  "username": String,        // Username (unique)
  "email": String,          // Email address
  "fullName": String,       // Full name
  "age": int,               // Age of user
  "country": String,        // Country of residence
  "bio": String,            // User biography
  "active": boolean         // Active/inactive status
}
```

### ApiResponse<T> Wrapper

```java
{
  "success": boolean,        // Success indicator
  "message": String,        // Response message
  "data": T                 // Generic data object
}
```

## 🔌 API Endpoints

### 1. Get All Users
```
GET /api/users
```
Returns all user profiles in the system.

**Response Example:**
```json
{
  "success": true,
  "message": "Total 10 users retrieved successfully",
  "data": [
    {
      "userId": 1,
      "username": "john_doe",
      "email": "john@example.com",
      ...
    }
  ]
}
```

---

### 2. Get User by ID
```
GET /api/users/{userId}
```
Returns a specific user profile by ID.

**Response (200 OK):**
```json
{
  "success": true,
  "message": "User profile retrieved successfully",
  "data": {
    "userId": 1,
    "username": "john_doe",
    ...
  }
}
```

**Response (404 Not Found):**
```json
{
  "success": false,
  "message": "User not found with id: 999",
  "data": null
}
```

---

### 3. Search by Username
```
GET /api/users/search/username/{username}
```
Searches for a user by username (case-insensitive).

**Response (200 OK):**
```json
{
  "success": true,
  "message": "User found by username",
  "data": { ... }
}
```

---

### 4. Search by Country
```
GET /api/users/search/country/{country}
```
Searches for users by country (case-insensitive).

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Found 3 users from USA",
  "data": [ ... ]
}
```

---

### 5. Search by Age Range
```
GET /api/users/search/age-range?minAge={min}&maxAge={max}
```
Searches for users within an age range.

**Query Parameters:**
- `minAge`: Minimum age (inclusive)
- `maxAge`: Maximum age (inclusive)

**Response:**
```json
{
  "success": true,
  "message": "Found 5 users in age range 25-30",
  "data": [ ... ]
}
```

---

### 6. Get Active Users
```
GET /api/users/search/active
```
Returns all active user profiles.

---

### 7. Get Inactive Users
```
GET /api/users/search/inactive
```
Returns all inactive user profiles.

---

### 8. Create User
```
POST /api/users
Content-Type: application/json

{
  "username": "new_user",
  "email": "new@example.com",
  "fullName": "New User",
  "age": 25,
  "country": "USA",
  "bio": "My bio"
}
```

**Response (201 Created):**
```json
{
  "success": true,
  "message": "User profile created successfully",
  "data": {
    "userId": 11,
    "username": "new_user",
    ...
  }
}
```

**Response (400 Bad Request):**
```json
{
  "success": false,
  "message": "Missing required fields: username, email, fullName, country",
  "data": null
}
```

---

### 9. Update User
```
PUT /api/users/{userId}
Content-Type: application/json

{
  "username": "updated_username",
  "email": "updated@example.com",
  "fullName": "Updated Name",
  "age": 30,
  "country": "Canada",
  "bio": "Updated bio"
}
```

**Response (200 OK):**
```json
{
  "success": true,
  "message": "User profile updated successfully",
  "data": { ... }
}
```

---

### 10. Activate User
```
PATCH /api/users/{userId}/activate
```
Activates a user profile.

**Response (200 OK):**
```json
{
  "success": true,
  "message": "User profile activated successfully",
  "data": {
    "userId": 5,
    ...
    "active": true
  }
}
```

---

### 11. Deactivate User
```
PATCH /api/users/{userId}/deactivate
```
Deactivates a user profile.

**Response (200 OK):**
```json
{
  "success": true,
  "message": "User profile deactivated successfully",
  "data": {
    "userId": 5,
    ...
    "active": false
  }
}
```

---

### 12. Delete User
```
DELETE /api/users/{userId}
```
Permanently deletes a user profile.

**Response (200 OK):**
```json
{
  "success": true,
  "message": "User profile deleted successfully",
  "data": null
}
```

---

## 📝 Sample Users (Pre-loaded)

The API initializes with 10 diverse user profiles:

| ID | Username | Full Name | Age | Country | Active |
|:--:|----------|-----------|-----|---------|--------|
| 1 | john_doe | John Doe | 28 | USA | Yes |
| 2 | jane_smith | Jane Smith | 32 | Canada | Yes |
| 3 | carlos_silva | Carlos Silva | 25 | Brazil | Yes |
| 4 | emma_wilson | Emma Wilson | 29 | UK | Yes |
| 5 | alex_mueller | Alex Mueller | 35 | Germany | No |
| 6 | sophia_garcia | Sophia Garcia | 26 | Spain | Yes |
| 7 | marco_rossi | Marco Rossi | 31 | Italy | Yes |
| 8 | yuki_tanaka | Yuki Tanaka | 24 | Japan | Yes |
| 9 | paris_kong | Paris Kong | 27 | Hong Kong | No |
| 10 | anna_mueller | Anna Mueller | 30 | Germany | Yes |

---

## ✅ Testing

Comprehensive testing guide available in `TESTING_GUIDE.md`.

**Test Coverage:**
- ✅ All 12 endpoints
- ✅ Username search
- ✅ Country filtering
- ✅ Age range filtering
- ✅ Active/inactive filtering
- ✅ User activation/deactivation
- ✅ Error handling (400, 404)
- ✅ CRUD operations
- ✅ ApiResponse wrapping validation

---

## 🔍 HTTP Status Codes Used

| Code | Status | Usage |
|------|--------|-------|
| 200 | OK | Successful GET, PUT, PATCH, DELETE requests |
| 201 | Created | Successful POST request |
| 400 | Bad Request | Invalid input, missing fields, validation errors |
| 404 | Not Found | User ID doesn't exist |

---

## 🚀 Example Requests (using cURL)

### Get all users
```bash
curl http://localhost:8080/api/users
```

### Get user by ID
```bash
curl http://localhost:8080/api/users/1
```

### Search by username
```bash
curl http://localhost:8080/api/users/search/username/john_doe
```

### Search by country
```bash
curl http://localhost:8080/api/users/search/country/USA
```

### Search by age range
```bash
curl "http://localhost:8080/api/users/search/age-range?minAge=25&maxAge=30"
```

### Get active users
```bash
curl http://localhost:8080/api/users/search/active
```

### Create new user
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "new_user",
    "email": "new@example.com",
    "fullName": "New User",
    "age": 28,
    "country": "France",
    "bio": "New user bio"
  }'
```

### Update user
```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "John Updated",
    "age": 29,
    "bio": "Updated bio"
  }'
```

### Activate user
```bash
curl -X PATCH http://localhost:8080/api/users/5/activate
```

### Deactivate user
```bash
curl -X PATCH http://localhost:8080/api/users/1/deactivate
```

### Delete user
```bash
curl -X DELETE http://localhost:8080/api/users/10
```

---

## 📚 Technology Stack

- **Framework:** Spring Boot 3.2.0
- **Language:** Java 21
- **Build Tool:** Maven
- **Database:** In-memory (ArrayList) - easily replaceable with JPA
- **Response Wrapping:** Custom ApiResponse<T> generic wrapper
- **Annotations:** Lombok for boilerplate reduction

---

## 🔧 Configuration

### application.properties

```properties
spring.application.name=User Profile API
server.port=8080
spring.application.description=Comprehensive User Profile Management API
logging.level.com.userprofile=DEBUG
```

Modify `server.port` to run on a different port if needed.

---

## 📖 Documentation Files

1. **README.md** - Project overview and API documentation (this file)
2. **TESTING_GUIDE.md** - Detailed testing instructions with examples
3. **SOLUTION.md** - Design patterns and implementation details
4. **QUICKSTART.md** - Quick reference guide
5. **pom.xml** - Maven dependencies and build configuration

---

## 🎓 Key Features

1. **Response Wrapping** - All responses wrapped in ApiResponse<T>
2. **Advanced Search** - Search by username, country, age range
3. **User Status Management** - Activate/deactivate users
4. **Input Validation** - Email, age, required fields validation
5. **Diverse Sample Data** - 10 users from different countries
6. **User-Friendly Messages** - Clear, descriptive response messages
7. **Generic API Response** - Type-safe response wrapper using generics
8. **Error Handling** - Comprehensive error messages with status codes

---

## 🔄 Future Enhancements

- Database integration (SQL/NoSQL)
- User authentication and authorization
- Email validation with verification
- Password management
- Profile picture uploads
- User relationships/followers
- Activity logging
- Role-based access control
- Unit and integration tests

---

## 📞 Support

For issues or questions, refer to:
- TESTING_GUIDE.md for test examples
- SOLUTION.md for architecture details
- Application logs for debugging
- Spring Boot documentation: https://spring.io/projects/spring-boot

---

**Last Updated:** February 2026
**Version:** 1.0.0
**Points:** Bonus - User Profile API (20 Extra Points)
