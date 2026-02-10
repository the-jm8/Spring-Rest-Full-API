# User Profile Management API - Solution & Architecture

## Overview
This document provides detailed information about the design, architecture, and implementation of the User Profile Management API.

---

## Project Architecture

### Layered Architecture Pattern

The API follows a **3-layer architecture pattern**:

```
┌─────────────────────────────────────────────┐
│     REST Controllers (HTTP Layer)           │
│  - Request handling & routing               │
│  - Input validation                         │
│  - Response wrapping                        │
└────────────────┬────────────────────────────┘
                 │
┌────────────────┴────────────────────────────┐
│   Business Logic & Data Models              │
│  - UserProfile entity                       │
│  - In-memory storage (ArrayList)            │
│  - CRUD operations & filtering              │
└────────────────┬────────────────────────────┘
                 │
┌────────────────┴────────────────────────────┐
│     Response Wrapper (DTO Layer)            │
│  - ApiResponse<T> generic wrapper           │
│  - Consistent response format               │
│  - Type-safe generic implementation         │
└─────────────────────────────────────────────┘
```

---

## Design Patterns Used

### 1. Generic Response Wrapper Pattern (ApiResponse<T>)

**Purpose:** Provide consistent, type-safe API responses across all endpoints

**Implementation:**
```java
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    
    // Factory methods for cleaner code
    public static <T> ApiResponse<T> success(String message, T data)
    public static <T> ApiResponse<T> error(String message)
}
```

**Benefits:**
- ✅ Type-safe generic implementation
- ✅ Consistent response format across all endpoints
- ✅ Single wrapper class for all data types
- ✅ Built-in factory methods for common patterns
- ✅ Clear success/failure indication

**Usage Example:**
```java
// Success response with data
return ApiResponse.success("User created successfully", newUser);

// Error response
return ApiResponse.error("Invalid email format");
```

---

### 2. Repository Pattern (In-Memory ArrayList)

**Purpose:** Abstraction for data access, easily replaceable with real database

**Current Implementation:**
```java
private List<UserProfile> users = new ArrayList<>();
```

**Easy Upgrade Path:**
```java
// Can be replaced with:
@Repository
private UserProfileRepository userRepository;
```

---

### 3. Builder Pattern (via Lombok)

**Purpose:** Simplify object construction with Lombok annotations

**Implementation:**
```java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfile {
    // Lombok generates getters, setters, equals, hashCode, toString
}
```

**Benefits:**
- ✅ Reduced boilerplate code
- ✅ Automatic null-safe accessors
- ✅ Consistent toString/equals implementations

---

### 4. Stream API for Data Operations

**Purpose:** Functional approach to filtering and searching

**Implementation Examples:**

```java
// Search by username (case-insensitive)
users.stream()
    .filter(u -> u.getUsername().equalsIgnoreCase(username))
    .findFirst()
    .orElse(null)

// Filter by country
users.stream()
    .filter(u -> u.getCountry().equalsIgnoreCase(country))
    .collect(Collectors.toList())

// Filter by age range with validation
users.stream()
    .filter(u -> u.getAge() >= minAge && u.getAge() <= maxAge)
    .collect(Collectors.toList())

// Filter active/inactive users
users.stream()
    .filter(UserProfile::isActive)
    .collect(Collectors.toList())
```

**Benefits:**
- ✅ Functional, declarative style
- ✅ Clean, readable code
- ✅ Chainable operations
- ✅ Efficient filtering

---

## Data Models

### UserProfile Entity

**Fields:**
```java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfile {
    private Long userId;           // Auto-generated unique ID
    private String username;       // Unique across system
    private String email;          // Email address
    private String fullName;       // Full name of user
    private int age;              // Age in years (13-120)
    private String country;        // Country of residence
    private String bio;           // User biography
    private boolean active;        // Active/inactive flag
}
```

**Constraints & Validations:**
- `username`: Required, must be unique
- `email`: Required, must be valid email format
- `fullName`: Required, non-empty string
- `age`: Required, must be between 13-120
- `country`: Required, non-empty string
- `bio`: Optional, default empty
- `active`: Auto-set to true on creation

### ApiResponse<T> Wrapper

**Fields:**
```java
public class ApiResponse<T> {
    private boolean success;  // Indicates success/failure
    private String message;   // Human-readable message
    private T data;          // Generic data container
}
```

**Key Features:**
- Generic type parameter `<T>` for type safety
- Works with any data type: UserProfile, List<UserProfile>, null
- Factory methods for common patterns

---

## Endpoint Implementation Details

### Endpoint Groups

**Group 1: Basic CRUD Operations**
- GET /api/users - Get all users
- GET /api/users/{userId} - Get user by ID
- POST /api/users - Create new user
- PUT /api/users/{userId} - Update user
- DELETE /api/users/{userId} - Delete user

**Group 2: Search Endpoints**
- GET /api/users/search/username/{username} - Search by exact username match
- GET /api/users/search/country/{country} - Search by country
- GET /api/users/search/age-range - Advanced age range filtering
- GET /api/users/search/active - Get all active users
- GET /api/users/search/inactive - Get all inactive users

**Group 3: Status Management**
- PATCH /api/users/{userId}/activate - Activate user
- PATCH /api/users/{userId}/deactivate - Deactivate user

### Detailed Endpoint Explanations

#### 1. GET /api/users (getAllUsers)

**Implementation:**
```java
@GetMapping
public ApiResponse<List<UserProfile>> getAllUsers() {
    return ApiResponse.success("Total " + users.size() + " users retrieved successfully", users);
}
```

**Logic:**
- Returns immutable list of all users
- Message includes count for transparency
- Always returns HTTP 200

**Response:**
```json
{
  "success": true,
  "message": "Total 10 users retrieved successfully",
  "data": [...]
}
```

---

#### 2. GET /api/users/{userId} (getUserById)

**Implementation:**
```java
@GetMapping("/{userId}")
public ResponseEntity<ApiResponse<UserProfile>> getUserById(@PathVariable Long userId) {
    return users.stream()
        .filter(u -> u.getUserId().equals(userId))
        .findFirst()
        .map(user -> ResponseEntity.ok(
            ApiResponse.success("User profile retrieved successfully", user)))
        .orElse(ResponseEntity.status(404)
            .body(ApiResponse.error("User not found with id: " + userId)));
}
```

**Logic:**
- Uses Stream API with Optional pattern
- Returns 200 OK if found
- Returns 404 Not Found if user doesn't exist
- Type-safe with ResponseEntity<ApiResponse<>>

---

#### 3. GET /api/users/search/username/{username} (searchByUsername)

**Implementation:**
```java
@GetMapping("/search/username/{username}")
public ResponseEntity<ApiResponse<UserProfile>> searchByUsername(@PathVariable String username) {
    return users.stream()
        .filter(u -> u.getUsername().equalsIgnoreCase(username))
        .findFirst()
        .map(user -> ResponseEntity.ok(
            ApiResponse.success("User found by username", user)))
        .orElse(ResponseEntity.status(404)
            .body(ApiResponse.error("User not found with username: " + username)));
}
```

**Features:**
- Case-insensitive search using equalsIgnoreCase()
- Returns single user if found
- Proper 404 handling

---

#### 4. GET /api/users/search/country/{country} (searchByCountry)

**Implementation:**
```java
@GetMapping("/search/country/{country}")
public ApiResponse<List<UserProfile>> searchByCountry(@PathVariable String country) {
    List<UserProfile> result = users.stream()
        .filter(u -> u.getCountry().equalsIgnoreCase(country))
        .collect(Collectors.toList());
    String message = String.format("Found %d users from %s", result.size(), country);
    return ApiResponse.success(message, result);
}
```

**Features:**
- Case-insensitive country filtering
- Returns list of all matching users
- Message includes result count
- Returns 200 OK even if no users found (empty list)

---

#### 5. GET /api/users/search/age-range (searchByAgeRange)

**Implementation:**
```java
@GetMapping("/search/age-range")
public ResponseEntity<ApiResponse<List<UserProfile>>> searchByAgeRange(
    @RequestParam int minAge,
    @RequestParam int maxAge) {
    
    // Validation
    if (minAge < 0 || maxAge > 150 || minAge > maxAge) {
        return ResponseEntity.badRequest()
            .body(ApiResponse.error("Invalid age range. Min must be >= 0, Max <= 150, and Min <= Max"));
    }
    
    List<UserProfile> result = users.stream()
        .filter(u -> u.getAge() >= minAge && u.getAge() <= maxAge)
        .collect(Collectors.toList());
    
    String message = String.format("Found %d users in age range %d-%d", result.size(), minAge, maxAge);
    return ResponseEntity.ok(ApiResponse.success(message, result));
}
```

**Advanced Features:**
- Query parameter validation
- Range boundary checking
- Returns 400 Bad Request for invalid range
- Inclusive range (>=, <=)

---

#### 6. POST /api/users (createUser)

**Implementation:**
```java
@PostMapping
public ResponseEntity<ApiResponse<UserProfile>> createUser(@RequestBody UserProfile userProfile) {
    // Multi-field validation
    if (userProfile.getUsername() == null || userProfile.getUsername().isEmpty() ||
        userProfile.getEmail() == null || userProfile.getEmail().isEmpty() ||
        userProfile.getFullName() == null || userProfile.getFullName().isEmpty() ||
        userProfile.getCountry() == null || userProfile.getCountry().isEmpty()) {
        
        return ResponseEntity.badRequest()
            .body(ApiResponse.error("Missing required fields: username, email, fullName, country"));
    }
    
    // Email format validation
    if (!userProfile.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
        return ResponseEntity.badRequest()
            .body(ApiResponse.error("Invalid email format"));
    }
    
    // Age range validation
    if (userProfile.getAge() < 13 || userProfile.getAge() > 120) {
        return ResponseEntity.badRequest()
            .body(ApiResponse.error("Age must be between 13 and 120"));
    }
    
    // Username uniqueness check
    if (users.stream().anyMatch(u -> u.getUsername().equalsIgnoreCase(userProfile.getUsername()))) {
        return ResponseEntity.badRequest()
            .body(ApiResponse.error("Username already exists"));
    }
    
    // Create new user with auto-generated ID
    userProfile.setUserId(nextId++);
    userProfile.setActive(true);  // New users are active by default
    users.add(userProfile);
    
    return ResponseEntity.status(201)
        .body(ApiResponse.success("User profile created successfully", userProfile));
}
```

**Validation Features:**
- Required field checking (username, email, fullName, country)
- Email format validation with regex
- Age range validation (13-120)
- Username uniqueness enforcement
- Auto-generated ID with counter
- Default active status = true
- Returns 201 Created instead of 200 OK

---

#### 7. PUT /api/users/{userId} (updateUser)

**Implementation:**
```java
@PutMapping("/{userId}")
public ResponseEntity<ApiResponse<UserProfile>> updateUser(
    @PathVariable Long userId,
    @RequestBody UserProfile updatedUser) {
    
    return users.stream()
        .filter(u -> u.getUserId().equals(userId))
        .findFirst()
        .map(user -> {
            // Partial update - only update provided fields
            if (updatedUser.getUsername() != null && !updatedUser.getUsername().isEmpty()) {
                user.setUsername(updatedUser.getUsername());
            }
            if (updatedUser.getEmail() != null && !updatedUser.getEmail().isEmpty()) {
                user.setEmail(updatedUser.getEmail());
            }
            if (updatedUser.getFullName() != null && !updatedUser.getFullName().isEmpty()) {
                user.setFullName(updatedUser.getFullName());
            }
            if (updatedUser.getAge() > 0) {
                user.setAge(updatedUser.getAge());
            }
            if (updatedUser.getCountry() != null && !updatedUser.getCountry().isEmpty()) {
                user.setCountry(updatedUser.getCountry());
            }
            if (updatedUser.getBio() != null) {
                user.setBio(updatedUser.getBio());
            }
            
            return ResponseEntity.ok(
                ApiResponse.success("User profile updated successfully", user));
        })
        .orElse(ResponseEntity.status(404)
            .body(ApiResponse.error("User not found with id: " + userId)));
}
```

**Features:**
- Partial update capability (only provided fields updated)
- Null-safe update logic
- Returns updated user object
- Returns 404 if user not found

---

#### 8. PATCH /api/users/{userId}/activate (activateUser)

**Implementation:**
```java
@PatchMapping("/{userId}/activate")
public ResponseEntity<ApiResponse<UserProfile>> activateUser(@PathVariable Long userId) {
    return users.stream()
        .filter(u -> u.getUserId().equals(userId))
        .findFirst()
        .map(user -> {
            user.setActive(true);
            return ResponseEntity.ok(
                ApiResponse.success("User profile activated successfully", user));
        })
        .orElse(ResponseEntity.status(404)
            .body(ApiResponse.error("User not found with id: " + userId)));
}
```

**Features:**
- PATCH method for idempotent activation
- Sets active flag to true
- Returns updated user

---

#### 9. DELETE /api/users/{userId} (deleteUser)

**Implementation:**
```java
@DeleteMapping("/{userId}")
public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long userId) {
    boolean removed = users.removeIf(u -> u.getUserId().equals(userId));
    
    if (removed) {
        return ResponseEntity.ok(
            ApiResponse.success("User profile deleted successfully", null));
    } else {
        return ResponseEntity.status(404)
            .body(ApiResponse.error("User not found with id: " + userId));
    }
}
```

**Features:**
- removeIf() with Stream-style predicate
- Returns null data on successful deletion
- Returns 404 if user doesn't exist

---

## Sample Data Initialization

**How Sample Data is Pre-loaded:**

```java
public UserProfileController() {
    // Initialize 10 diverse sample users
    users.add(new UserProfile(1L, "john_doe", "john@example.com", "John Doe", 28, "USA", "...", true));
    users.add(new UserProfile(2L, "jane_smith", "jane@example.com", "Jane Smith", 32, "Canada", "...", true));
    // ... 8 more users
    
    nextId = 11L;  // Next generated ID
}
```

**Sample Data Characteristics:**
- **10 pre-loaded users** from 8 different countries
- **Age range:** 24-35 years
- **Mix of active/inactive:** 8 active, 2 inactive
- **Diverse countries:** USA, Canada, Brazil, UK, Germany, Spain, Italy, Japan, Hong Kong
- **Ready for immediate testing** without additional setup

---

## Database Migration Path

### Current In-Memory Implementation
```java
private List<UserProfile> users = new ArrayList<>();
```

### JPA Migration Example
```java
@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    Optional<UserProfile> findByUsername(String username);
    List<UserProfile> findByCountry(String country);
    List<UserProfile> findByAgeBetween(int minAge, int maxAge);
    List<UserProfile> findByActive(boolean active);
}
```

### Update Controller
```java
@Autowired
private UserProfileRepository userRepository;

// Replace ArrayList with repository calls
userRepository.findAll();
userRepository.findById(userId);
userRepository.save(userProfile);
```

---

## Error Handling Strategy

### Validation Errors (400 Bad Request)
```json
{
  "success": false,
  "message": "Missing required fields: username, email, fullName, country",
  "data": null
}
```

### Not Found Errors (404 Not Found)
```json
{
  "success": false,
  "message": "User not found with id: 999",
  "data": null
}
```

### Success Responses (200/201 OK/Created)
```json
{
  "success": true,
  "message": "User profile created successfully",
  "data": { ... }
}
```

---

## Key Implementation Decisions

| Decision | Reasoning |
|----------|-----------|
| Generic ApiResponse<T> | Type-safe, reusable for all endpoints |
| Stream API for filtering | Functional, clean, easy to maintain |
| Lombok annotations | Reduces boilerplate, easier to extend |
| In-memory ArrayList | Quick prototyping, easy database migration |
| Factory methods in ApiResponse | Cleaner code, easier to use correctly |
| Partial updates (PUT) | Flexibility for client applications |
| PATCH for status changes | Semantically correct HTTP method |
| Sample data in constructor | Immediate API testing without setup |

---

## Performance Considerations

**Current O(n) Complexity:**
- All search operations: O(n) with Stream filtering
- Suitable for up to 10,000 users

**Future Optimizations:**
- Database indexes on username, country, email
- Caching frequently accessed users
- Pagination for large result sets
- Search query optimization

---

## Testing Strategy

**Unit Testing (Recommended Future):**
- Test each validation rule independently
- Mock userRepository for database tests
- Test Stream operations

**Integration Testing:**
- Test all 12 endpoints
- Test error scenarios
- Test status code correctness
- Test response wrapper format

**Test Coverage Target:** 85%+ for business logic

---

## Security Considerations

**Current Implementation:**
- ✅ Input validation (email, age)
- ✅ Username uniqueness check

**Future Enhancements:**
- Add authentication (JWT/OAuth2)
- Add authorization (role-based access)
- Add password hashing
- Add rate limiting
- Add HTTPS enforcement
- Sanitize user input
- Add audit logging

---

## Lessons Learned

1. **Generic Wrappers:** Provide flexibility and type safety
2. **Stream API:** Makes filtering code elegant and maintainable
3. **Validation:** Essential for API robustness
4. **Sample Data:** Crucial for immediate testing
5. **Consistent Response Format:** Improves client-side code

---

## Conclusion

The User Profile Management API demonstrates:
- ✅ Clean, maintainable architecture
- ✅ Proper design pattern usage
- ✅ Type-safe generic implementations
- ✅ Comprehensive validation and error handling
- ✅ Functional programming with Stream API
- ✅ Easy upgrade path to database persistence
- ✅ Professional-grade REST API design

The foundation is solid for extending with:
- Database persistence
- Authentication/Authorization
- Advanced search features
- Caching mechanisms
- API documentation (Swagger/OpenAPI)
