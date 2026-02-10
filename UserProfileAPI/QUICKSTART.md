# User Profile Management API - Quick Start Guide

## 🚀 Quick Start (5 Minutes)

### Step 1: Build the Project
```bash
cd UserProfileAPI
mvn clean install
```

### Step 2: Run the Application
```bash
mvn spring-boot:run
```

**API Available at:** `http://localhost:8080/api/users`

---

## 🔥 Quick Reference - All Endpoints

### Read Operations (GET)

| Method | Endpoint | Example | Returns |
|--------|----------|---------|---------|
| GET | `/api/users` | All users | List[10] |
| GET | `/api/users/1` | User by ID | UserProfile |
| GET | `/api/users/search/username/john_doe` | Search username | UserProfile |
| GET | `/api/users/search/country/USA` | Search country | List[1] |
| GET | `/api/users/search/age-range?minAge=25&maxAge=30` | Age range search | List[5] |
| GET | `/api/users/search/active` | Active users | List[8] |
| GET | `/api/users/search/inactive` | Inactive users | List[2] |

### Write Operations (POST/PUT/PATCH/DELETE)

| Method | Endpoint | Purpose |
|--------|----------|---------|
| POST | `/api/users` | Create new user |
| PUT | `/api/users/1` | Update user |
| PATCH | `/api/users/1/activate` | Activate user |
| PATCH | `/api/users/1/deactivate` | Deactivate user |
| DELETE | `/api/users/1` | Delete user |

---

## 📋 Sample Requests (Copy & Paste Ready)

### Get All Users
```bash
curl http://localhost:8080/api/users
```

### Get User by ID
```bash
curl http://localhost:8080/api/users/1
```

### Search by Username (Case-Insensitive)
```bash
curl http://localhost:8080/api/users/search/username/john_doe
```

### Search by Country
```bash
curl http://localhost:8080/api/users/search/country/USA
```

### Search by Age Range
```bash
curl "http://localhost:8080/api/users/search/age-range?minAge=25&maxAge=30"
```

### Get Active Users
```bash
curl http://localhost:8080/api/users/search/active
```

### Get Inactive Users
```bash
curl http://localhost:8080/api/users/search/inactive
```

### Create New User
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "new_user",
    "email": "new@example.com",
    "fullName": "New User",
    "age": 28,
    "country": "France",
    "bio": "My bio"
  }'
```

### Update User
```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "John Updated",
    "age": 29
  }'
```

### Activate User
```bash
curl -X PATCH http://localhost:8080/api/users/5/activate
```

### Deactivate User
```bash
curl -X PATCH http://localhost:8080/api/users/1/deactivate
```

### Delete User
```bash
curl -X DELETE http://localhost:8080/api/users/10
```

---

## ✅ Using Postman (Recommended)

### Import Requests

1. Open Postman
2. Create new collection: "User Profile API"
3. Add requests:

**Request 1: Get All Users**
- Method: GET
- URL: `http://localhost:8080/api/users`

**Request 2: Get User by ID**
- Method: GET
- URL: `http://localhost:8080/api/users/1`

**Request 3: Search by Country**
- Method: GET
- URL: `http://localhost:8080/api/users/search/country/USA`

**Request 4: Search by Age Range**
- Method: GET
- URL: `http://localhost:8080/api/users/search/age-range?minAge=25&maxAge=30`

**Request 5: Create User**
- Method: POST
- URL: `http://localhost:8080/api/users`
- Headers: `Content-Type: application/json`
- Body:
```json
{
  "username": "new_user",
  "email": "new@example.com",
  "fullName": "New User",
  "age": 28,
  "country": "France",
  "bio": "My bio"
}
```

**Request 6: Update User**
- Method: PUT
- URL: `http://localhost:8080/api/users/1`
- Headers: `Content-Type: application/json`
- Body:
```json
{
  "fullName": "John Updated",
  "age": 29
}
```

**Request 7: Activate User**
- Method: PATCH
- URL: `http://localhost:8080/api/users/5/activate`

**Request 8: Delete User**
- Method: DELETE
- URL: `http://localhost:8080/api/users/10`

---

## 🎯 Response Format

All responses follow this format:

```json
{
  "success": true,
  "message": "Descriptive message",
  "data": { }
}
```

---

## 📊 Pre-loaded Users

| ID | Username | Full Name | Age | Country | Active |
|:--:|----------|-----------|-----|---------|--------|
| 1 | john_doe | John Doe | 28 | USA | ✅ |
| 2 | jane_smith | Jane Smith | 32 | Canada | ✅ |
| 3 | carlos_silva | Carlos Silva | 25 | Brazil | ✅ |
| 4 | emma_wilson | Emma Wilson | 29 | UK | ✅ |
| 5 | alex_mueller | Alex Mueller | 35 | Germany | ❌ |
| 6 | sophia_garcia | Sophia Garcia | 26 | Spain | ✅ |
| 7 | marco_rossi | Marco Rossi | 31 | Italy | ✅ |
| 8 | yuki_tanaka | Yuki Tanaka | 24 | Japan | ✅ |
| 9 | paris_kong | Paris Kong | 27 | Hong Kong | ❌ |
| 10 | anna_mueller | Anna Mueller | 30 | Germany | ✅ |

---

## 🔧 Configuration

Default configuration in `application.properties`:
```properties
spring.application.name=User Profile API
server.port=8080
```

**Change port:**
```properties
server.port=9090
```

---

## 🐛 Troubleshooting

### Port Already in Use
```bash
# Windows: Find process using port 8080
netstat -ano | findstr :8080

# Kill the process
taskkill /PID <PID> /F

# Or change port in application.properties
server.port=8081
```

### Build Fails
```bash
# Clear Maven cache
mvn clean
mvn install
```

### Application Won't Start
- Check Java version: `java -version` (needs Java 21+)
- Check Maven: `mvn -version`
- Check logs for error messages

---

## 📚 More Information

- **Full documentation:** Read [README.md](README.md)
- **Test guide:** Read [TESTING_GUIDE.md](TESTING_GUIDE.md)
- **Architecture:** Read [SOLUTION.md](SOLUTION.md)

---

## 🎓 Key Concepts

### ApiResponse<T> Wrapper
All responses wrapped in generic `ApiResponse<T>`:
- `success`: boolean flag
- `message`: human-readable message
- `data`: generic data (UserProfile, List, null)

### Validation Rules
- **Username:** Required, unique across system
- **Email:** Required, must be valid format
- **FullName:** Required, non-empty
- **Age:** 13-120 years old
- **Country:** Required, non-empty

### Search Features
- **Username:** Case-insensitive exact match
- **Country:** Case-insensitive filtering
- **Age Range:** Inclusive min/max parameters
- **Status:** Filter by active/inactive

---

## 🚀 Next Steps

1. Build: `mvn clean install`
2. Run: `mvn spring-boot:run`
3. Test: Use Postman or cURL
4. Extend: Add database, authentication, etc.

---

## 💡 Pro Tips

✅ Use `@RequestBody` validation for better error messages  
✅ Test all endpoints before deploying  
✅ Use Postman environment variables for base URL  
✅ Check API logs for debugging  
✅ Keep sample data for development

---

Good luck! 🎉
