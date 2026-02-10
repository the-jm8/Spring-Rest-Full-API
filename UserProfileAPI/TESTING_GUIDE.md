# User Profile Management API - Testing Guide

## Overview
This document provides comprehensive testing instructions for the User Profile Management API. The API includes 12 endpoints for managing user profiles with advanced search and filtering capabilities.

---

## Sample Users (Pre-loaded in API)

The API initializes with 10 sample users from different countries:

| ID | Username | Full Name | Age | Country | Active |
|---|---|---|---|---|---|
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

## Testing Instructions by Endpoint

### 1. GET /api/users - Get All Users

**Test:**
```
GET http://localhost:8080/api/users
```

**Expected Response (200 OK):**
```json
{
  "success": true,
  "message": "Total 10 users retrieved successfully",
  "data": [
    {
      "userId": 1,
      "username": "john_doe",
      "email": "john@example.com",
      "fullName": "John Doe",
      "age": 28,
      "country": "USA",
      "bio": "Software engineer passion about Java",
      "active": true
    },
    ...
  ]
}
```

**Verify:**
- ✅ success is true
- ✅ message contains total user count
- ✅ data array contains all 10 users
- ✅ All fields are present

---

### 2. GET /api/users/{userId} - Get User by ID

**Tests:**
- **Valid user ID (1):**
  ```
  GET http://localhost:8080/api/users/1
  ```
  Expected: 200 OK with John Doe user

- **Valid user ID (5):**
  ```
  GET http://localhost:8080/api/users/5
  ```
  Expected: 200 OK with Alex Mueller user

- **Non-existent user ID (999):**
  ```
  GET http://localhost:8080/api/users/999
  ```
  Expected: 404 Not Found with error message

**Response Format:**
```json
{
  "success": true,
  "message": "User profile retrieved successfully",
  "data": { ... }
}
```

Or (404):
```json
{
  "success": false,
  "message": "User not found with id: 999",
  "data": null
}
```

---

### 3. GET /api/users/search/username/{username} - Search by Username

**Tests:**
- **Existing username (case-insensitive):**
  ```
  GET http://localhost:8080/api/users/search/username/john_doe
  ```
  Expected: 200 OK with John Doe user

- **Uppercase username:**
  ```
  GET http://localhost:8080/api/users/search/username/JANE_SMITH
  ```
  Expected: 200 OK (case-insensitive match)

- **Non-existent username:**
  ```
  GET http://localhost:8080/api/users/search/username/nonexistent
  ```
  Expected: 404 Not Found

---

### 4. GET /api/users/search/country/{country} - Search by Country

**Tests:**
- **USA (1 user):**
  ```
  GET http://localhost:8080/api/users/search/country/USA
  ```
  Expected: 200 OK with 1 user (John Doe)

- **Germany (2 users):**
  ```
  GET http://localhost:8080/api/users/search/country/Germany
  ```
  Expected: 200 OK with 2 users (Alex Mueller, Anna Mueller)

- **Case-insensitive search:**
  ```
  GET http://localhost:8080/api/users/search/country/canada
  ```
  Expected: 200 OK with Jane Smith

- **Non-existent country:**
  ```
  GET http://localhost:8080/api/users/search/country/Atlantis
  ```
  Expected: 200 OK with empty array

**Response Format:**
```json
{
  "success": true,
  "message": "Found 2 users from Germany",
  "data": [ ... ]
}
```

---

### 5. GET /api/users/search/age-range - Search by Age Range

**Tests:**
- **Age 25-30 (5 users):**
  ```
  GET http://localhost:8080/api/users/search/age-range?minAge=25&maxAge=30
  ```
  Expected: 200 OK with 5 users

- **Age 30-35 (2 users):**
  ```
  GET http://localhost:8080/api/users/search/age-range?minAge=30&maxAge=35
  ```
  Expected: 200 OK - Marco Rossi (31), Alex Mueller (35), Anna Mueller (30)

- **Age 24-24 (1 user):**
  ```
  GET http://localhost:8080/api/users/search/age-range?minAge=24&maxAge=24
  ```
  Expected: 200 OK with Yuki Tanaka

- **Invalid range (min > max):**
  ```
  GET http://localhost:8080/api/users/search/age-range?minAge=50&maxAge=20
  ```
  Expected: 400 Bad Request

- **Negative age:**
  ```
  GET http://localhost:8080/api/users/search/age-range?minAge=-5&maxAge=30
  ```
  Expected: 400 Bad Request

**Response Format:**
```json
{
  "success": true,
  "message": "Found 5 users in age range 25-30",
  "data": [ ... ]
}
```

---

### 6. GET /api/users/search/active - Get Active Users

**Test:**
```
GET http://localhost:8080/api/users/search/active
```

**Expected Response (200 OK):**
```json
{
  "success": true,
  "message": "Found 8 active users",
  "data": [ 8 users ]
}
```

**Verify:**
- ✅ Returns 8 users (all except Alex Mueller and Paris Kong)
- ✅ All returned users have active: true

---

### 7. GET /api/users/search/inactive - Get Inactive Users

**Test:**
```
GET http://localhost:8080/api/users/search/inactive
```

**Expected Response (200 OK):**
```json
{
  "success": true,
  "message": "Found 2 inactive users",
  "data": [ 2 users ]
}
```

**Verify:**
- ✅ Returns 2 users (Alex Mueller, Paris Kong)
- ✅ All returned users have active: false

---

### 8. POST /api/users - Create User

**Test - Valid user:**
```
POST http://localhost:8080/api/users
Content-Type: application/json

{
  "username": "new_user",
  "email": "new@example.com",
  "fullName": "New User",
  "age": 28,
  "country": "France",
  "bio": "My bio"
}
```

**Expected Response (201 Created):**
```json
{
  "success": true,
  "message": "User profile created successfully",
  "data": {
    "userId": 11,
    "username": "new_user",
    "email": "new@example.com",
    "fullName": "New User",
    "age": 28,
    "country": "France",
    "bio": "My bio",
    "active": true
  }
}
```

**Additional Tests:**

- **Missing username:**
  ```json
  {
    "email": "test@example.com",
    "fullName": "Test User",
    "age": 25,
    "country": "USA"
  }
  ```
  Expected: 400 Bad Request - "Missing required fields"

- **Invalid email format:**
  ```json
  {
    "username": "test_user",
    "email": "invalid-email",
    "fullName": "Test User",
    "age": 25,
    "country": "USA"
  }
  ```
  Expected: 400 Bad Request - "Invalid email format"

- **Invalid age (too young):**
  ```json
  {
    "username": "child",
    "email": "child@example.com",
    "fullName": "Child User",
    "age": 5,
    "country": "USA"
  }
  ```
  Expected: 400 Bad Request - "Age must be between 13 and 120"

- **Invalid age (too old):**
  ```json
  {
    "username": "ancient",
    "email": "ancient@example.com",
    "fullName": "Ancient User",
    "age": 150,
    "country": "USA"
  }
  ```
  Expected: 400 Bad Request - "Age must be between 13 and 120"

- **Duplicate username:**
  ```json
  {
    "username": "john_doe",
    "email": "newemail@example.com",
    "fullName": "John Duplicate",
    "age": 25,
    "country": "USA"
  }
  ```
  Expected: 400 Bad Request - "Username already exists"

---

### 9. PUT /api/users/{userId} - Update User

**Test - Update existing user:**
```
PUT http://localhost:8080/api/users/1
Content-Type: application/json

{
  "fullName": "John Updated",
  "age": 29,
  "bio": "Updated bio"
}
```

**Expected Response (200 OK):**
```json
{
  "success": true,
  "message": "User profile updated successfully",
  "data": {
    "userId": 1,
    "username": "john_doe",
    "fullName": "John Updated",
    "age": 29,
    "bio": "Updated bio",
    ...
  }
}
```

**Test - Update non-existent user:**
```
PUT http://localhost:8080/api/users/999
Content-Type: application/json

{
  "fullName": "Updated Name"
}
```

**Expected Response (404 Not Found):**
```json
{
  "success": false,
  "message": "User not found with id: 999",
  "data": null
}
```

---

### 10. PATCH /api/users/{userId}/activate - Activate User

**Test - Activate inactive user:**
```
PATCH http://localhost:8080/api/users/5/activate
```

**Expected Response (200 OK):**
```json
{
  "success": true,
  "message": "User profile activated successfully",
  "data": {
    "userId": 5,
    "username": "alex_mueller",
    "active": true,
    ...
  }
}
```

**Verify:**
- ✅ active field is now true
- ✅ Message confirms activation

**Test - Activate non-existent user:**
```
PATCH http://localhost:8080/api/users/999/activate
```

**Expected Response (404 Not Found):**
```json
{
  "success": false,
  "message": "User not found with id: 999",
  "data": null
}
```

---

### 11. PATCH /api/users/{userId}/deactivate - Deactivate User

**Test - Deactivate active user:**
```
PATCH http://localhost:8080/api/users/1/deactivate
```

**Expected Response (200 OK):**
```json
{
  "success": true,
  "message": "User profile deactivated successfully",
  "data": {
    "userId": 1,
    "username": "john_doe",
    "active": false,
    ...
  }
}
```

**Test - Deactivate non-existent user:**
```
PATCH http://localhost:8080/api/users/999/deactivate
```

**Expected Response (404 Not Found)**

---

### 12. DELETE /api/users/{userId} - Delete User

**Test - Delete existing user:**
```
DELETE http://localhost:8080/api/users/10
```

**Expected Response (200 OK):**
```json
{
  "success": true,
  "message": "User profile deleted successfully",
  "data": null
}
```

**Verify deletion:**
```
GET http://localhost:8080/api/users/10
```
Expected: 404 Not Found

**Test - Delete non-existent user:**
```
DELETE http://localhost:8080/api/users/999
```

**Expected Response (404 Not Found):**
```json
{
  "success": false,
  "message": "User not found with id: 999",
  "data": null
}
```

---

## HTTP Status Code Coverage

✅ **2xx Success Codes:**
- `200 OK` - Successful GET, PUT, PATCH, DELETE requests
- `201 Created` - Successful POST request

✅ **4xx Client Error Codes:**
- `400 Bad Request` - Invalid input, missing fields, email format, age validation
- `404 Not Found` - User doesn't exist

---

## ApiResponse Wrapper Validation

**All responses should follow this structure:**
```json
{
  "success": boolean,
  "message": string,
  "data": object/array/null
}
```

**For success responses:**
- success should be true
- message should describe what was done
- data should contain the result

**For error responses:**
- success should be false
- message should describe the error
- data should be null

---

## Testing Summary

**Total Endpoints Tested:** 12
**Search Functionalities:**
- ✅ Username search (case-insensitive)
- ✅ Country filtering (case-insensitive)
- ✅ Age range filtering
- ✅ Active/inactive status filtering

**CRUD Operations:**
- ✅ Create (POST) with validation
- ✅ Read (GET)
- ✅ Update (PUT)
- ✅ Delete (DELETE)

**User Status Management:**
- ✅ Activate users
- ✅ Deactivate users

**Sample Data:**
- ✅ 10 users from 8 different countries
- ✅ Age range 24-35 years
- ✅ Mixed active/inactive status

---

## Running the Application

1. Navigate to UserProfileAPI folder:
   ```
   cd C:\Users\user\OneDrive\Desktop\WebAssign\UserProfileAPI
   ```

2. Build the project:
   ```
   mvn clean install
   ```

3. Run the application:
   ```
   mvn spring-boot:run
   ```

4. The API will start at: `http://localhost:8080/api/users`

---

## API Base URL
```
http://localhost:8080/api/users
```

## Tools for Testing
- **Postman** - Import requests and test all endpoints
- **cURL** - Command-line testing
- **VS Code REST Client** - Inline HTTP client
- **Thunder Client** - VS Code extension
