# User Profile Management API

An API for managing user profiles with search, activation/deactivation, and some nice organizational features. Built with Spring Boot and straightforward JSON responses.

## What it does

- Create and manage user profiles
- Search users by username, email, country, or age range
- Activate or deactivate user accounts
- Update profile information
- Delete user records
- All responses wrapped in a clean API response envelope

## Before you start

You need:
- Java 21+
- Maven 3.6+

That's it.

## Setting it up

Build it:

```bash
cd UserProfileAPI
mvn clean install
```

Run it:

```bash
mvn spring-boot:run
```

API starts at `http://localhost:8080/api/users`

## How it's organized

Standard Spring Boot structure with a response wrapper:

```
UserProfileAPI/
├── src/main/java/com/userprofile/
│   ├── UserProfileApplication.java          # Entry point
│   ├── controller/
│   │   └── UserProfileController.java       # API routes
│   ├── model/
│   │   └── UserProfile.java                 # User entity
│   └── dto/
│       └── ApiResponse.java                 # Response wrapper
├── src/main/resources/
│   └── application.properties                # Config
├── pom.xml                                  # Dependencies
├── TESTING_GUIDE.md                         # Test docs
├── SOLUTION.md                              # Design details
└── README.md                                # This file
```

## User profiles

A user record looks like this:

```
userId     - Auto-generated ID
username   - Their login name (unique)
email      - Email address
fullName   - Their full name
age        - How old they are
country    - Where they live
bio        - A short about-me
active     - Is their account active? (true/false)
```

## API responses

Everything comes back wrapped:

```json
{
  "success": true,
  "message": "What happened",
  "data": { /* actual data here */ }
}
```

## Using it

### Get all users
```
GET /api/users
```

### Get one user
```
GET /api/users/{id}
```

### Search by username
```
GET /api/users/search/username/john_doe
```

### Search by country
```
GET /api/users/search/country/USA
```

### Search by age range
```
GET /api/users/search/age-range?minAge=25&maxAge=35
```

### Get active users
```
GET /api/users/search/active
```

### Get inactive users
```
GET /api/users/search/inactive
```

### Create a user
```
POST /api/users
Content-Type: application/json

{
  "username": "jane_doc",
  "email": "jane@example.com",
  "fullName": "Jane Doctor",
  "age": 32,
  "country": "USA",
  "bio": "Software engineer"
}
```

### Update a user
```
PUT /api/users/{id}
Content-Type: application/json

{
  "fullName": "Jane Smith",
  "age": 33,
  "bio": "Senior engineer now"
}
```

### Activate a user
```
PATCH /api/users/{id}/activate
```

### Deactivate a user
```
PATCH /api/users/{id}/deactivate
```

### Delete a user
```
DELETE /api/users/{id}
```

## Examples

Get all users:
```bash
curl http://localhost:8080/api/users
```

Get user #3:
```bash
curl http://localhost:8080/api/users/3
```

Find john_doe:
```bash
curl http://localhost:8080/api/users/search/username/john_doe
```

Find everyone from USA:
```bash
curl http://localhost:8080/api/users/search/country/USA
```

Find users aged 25-30:
```bash
curl "http://localhost:8080/api/users/search/age-range?minAge=25&maxAge=30"
```

Create a new user:
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "bob_builder",
    "email": "bob@example.com",
    "fullName": "Bob Builder",
    "age": 28,
    "country": "Canada",
    "bio": "DevOps engineer"
  }'
```

Update user #2:
```bash
curl -X PUT http://localhost:8080/api/users/2 \
  -H "Content-Type: application/json" \
  -d '{
    "age": 33,
    "bio": "Updated bio"
  }'
```

Activate user #5:
```bash
curl -X PATCH http://localhost:8080/api/users/5/activate
```

Deactivate user #1:
```bash
curl -X PATCH http://localhost:8080/api/users/1/deactivate
```

Delete user #10:
```bash
curl -X DELETE http://localhost:8080/api/users/10
```

## Configuration

Runs on port 8080. To change it:

```properties
# In application.properties
server.port=8081
```

## Testing

Use Postman or cURL. Check TESTING_GUIDE.md for more examples.

## What to know

- Data lives in memory, resets on restart
- Usernames must be unique
- All responses are wrapped in ApiResponse<T>
- Missing fields in POST return 400
- Invalid IDs return 404
- Email should look like email (basic validation)
- Age and country are required

## Deploying

Build JAR:

```bash
mvn clean package
```

Run it:

```bash
java -jar target/user-profile-api-1.0.0.jar
```

## Troubleshooting

- Port 8080 in use? Change it in application.properties
- Java 21 not installed? Install the latest LTS JDK
- Maven not found? Install it or use mvnw
- API not responding? Check the logs in console

Look at the controller code or SOLUTION.md if you get stuck.
