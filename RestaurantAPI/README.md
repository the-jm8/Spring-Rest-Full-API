# Restaurant Menu Management API

An API for managing restaurant menus. Built with Spring Boot, it lets you create, read, update, and delete menu items. Pretty straightforward stuff.

## What does it do?

- Manage menu items (add, edit, delete)
- Filter items by category (appetizers, mains, desserts, etc.)
- Filter by price range
- Search through your menu
- Get full item details including whether it's vegetarian

## Before you start

You'll need:
- Java 21 or newer
- Maven 3.6+

Pretty standard stuff.

## Setting it up

Build the project:

```bash
cd RestaurantAPI
mvn clean install
```

Run it:

```bash
mvn spring-boot:run
```

The API starts on `http://localhost:8080`

## How it's organized

Simple Spring Boot structure:

```
RestaurantAPI/
├── src/main/java/com/restaurant/
│   ├── RestaurantApplication.java     # Startup file
│   ├── controller/
│   │   └── MenuController.java        # API routes
│   └── model/
│       └── MenuItem.java              # Menu item definition
├── src/main/resources/
│   └── application.properties        # Config
└── pom.xml                           # Dependencies
```

## Menu Items

Each item has:

```
id            - Auto-generated ID
name          - Item name (e.g., "Caesar Salad")
description   - What's in it
category      - "Appetizer", "Main Course", "Dessert", etc.
price         - How much it costs
isVegetarian  - Is it vegetarian? (true/false)
```

## Using the API

### Get all menu items
```
GET /api/menu
```

### Get one item
```
GET /api/menu/{id}
```

### Add a menu item
```
POST /api/menu
Content-Type: application/json

{
  "name": "Grilled Salmon",
  "description": "Fresh salmon with seasonal greens",
  "category": "Main Course",
  "price": 28.99,
  "isVegetarian": false
}
```

### Update an item
```
PUT /api/menu/{id}
Content-Type: application/json

{
  "name": "Pan-seared Salmon",
  "description": "Updated description",
  "category": "Main Course",
  "price": 29.99,
  "isVegetarian": false
}
```

### Delete an item
```
DELETE /api/menu/{id}
```

### Find items by category
```
GET /api/menu/category/Main%20Course
```

### Find items in a price range
```
GET /api/menu/price?minPrice=15&maxPrice=30
```

### Get all vegetarian options
```
GET /api/menu/vegetarian
```

## Examples

Add a new appetizer:
```bash
curl -X POST http://localhost:8080/api/menu \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Bruschetta",
    "description": "Toasted bread with tomatoes and basil",
    "category": "Appetizer",
    "price": 12.99,
    "isVegetarian": true
  }'
```

List everything:
```bash
curl http://localhost:8080/api/menu
```

Find items between $15-$25:
```bash
curl "http://localhost:8080/api/menu/price?minPrice=15&maxPrice=25"
```

Get all vegetarian main courses (you'd need to filter the category separately):
```bash
curl http://localhost:8080/api/menu/vegetarian
```

Get item #3:
```bash
curl http://localhost:8080/api/menu/3
```

## Configuration

The app runs on port 8080. To change it:

```properties
# In application.properties
server.port=8081
```

## Testing

Use Postman or cURL. That's all you need.

## Keep in mind

- Data lives in memory, so it resets when you restart
- Make sure prices are positive numbers
- Categories can be whatever you want
- The API returns 404 if an item doesn't exist
- Use proper JSON in requests

## Deploying

Build a JAR:

```bash
mvn clean package
```

Run it:

```bash
java -jar target/restaurant-api-1.0.0.jar
```

## Troubleshooting

Check the console output first. If the API won't start, make sure:
- Port 8080 isn't already in use
- Java 21 is installed
- Maven is installed

If individual requests fail, check that your JSON is valid.
