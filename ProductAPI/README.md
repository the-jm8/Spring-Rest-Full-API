# E-Commerce Product Catalog API

A REST API for managing products in an e-commerce store. It's built with Spring Boot and gives you everything you need to manage a product catalog - searching, filtering, pagination, the whole deal.

## What does it do?

- Add, update, delete, and retrieve products
- Filter by category, price range, availability
- Search across products by keyword
- Paginate results for large catalogs
- Proper error handling with meaningful HTTP status codes

## Requirements

You'll need Java 21+ and Maven 3.6+. That's pretty standard stuff.

## Building & Running

First, build it:

```bash
cd ProductAPI
mvn clean install
```

Then run it:

```bash
mvn spring-boot:run
```

That's it. The API will be available at `http://localhost:8080`

## Project Layout

Nothing fancy here - just a standard Spring Boot structure:

```
ProductAPI/
├── src/main/java/com/product/
│   ├── ProductApplication.java       # Main entry point
│   ├── controller/
│   │   └── ProductController.java    # All the REST endpoints
│   └── model/
│       └── Product.java              # The product object
├── src/main/resources/
│   └── application.properties        # Configuration
└── pom.xml                           # Dependencies
```

## What makes a Product?

```
id              - Auto-generated identifier
name            - Product name
description     - What it does
category        - What category it's in
price           - How much it costs
stock           - How many we have
rating          - 0-5 star rating
```

## Using the API

### Get all products
```
GET /api/products
```

Returns everything. Add `?page=0&limit=10` if you want pagination.

### Get one product
```
GET /api/products/{id}
```

### Create a product
```
POST /api/products
Content-Type: application/json

{
  "name": "Laptop",
  "description": "A powerful laptop",
  "category": "Electronics",
  "price": 999.99,
  "stock": 15,
  "rating": 4.5
}
```

### Update a product
```
PUT /api/products/{id}
Content-Type: application/json

{
  "name": "Updated name",
  "description": "Updated description",
  "category": "Electronics",
  "price": 1099.99,
  "stock": 10,
  "rating": 4.7
}
```

### Delete a product
```
DELETE /api/products/{id}
```

### Search by category
```
GET /api/products/category/Electronics
```

### Filter by price
```
GET /api/products/price-range?min=50&max=500
```

### Get in-stock items
```
GET /api/products/in-stock
```

### Search by keyword
```
GET /api/products/search?keyword=laptop
```

## Real-world Examples

Add a laptop to the catalog:
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "MacBook Pro",
    "description": "High-end laptop for developers",
    "category": "Computers",
    "price": 1499.00,
    "stock": 25,
    "rating": 4.8
  }'
```

List everything:
```bash
curl http://localhost:8080/api/products
```

Get product #5:
```bash
curl http://localhost:8080/api/products/5
```

Find electronics under $300:
```bash
curl "http://localhost:8080/api/products/category/Electronics" \
  | grep -i price
```

Or use filters:
```bash
curl "http://localhost:8080/api/products/price-range?min=0&max=300"
```

## Settings

The app runs on port 8080 by default. To change it, edit `application.properties`:

```properties
server.port=8081
```

## Testing

Use Postman, cURL, or write JUnit tests. All work fine.

## Things to know

- All data is in-memory, so it disappears when you restart
- You need valid product data - the API validates it
- Prices should be positive numbers
- Stock quantity must be >= 0
- Ratings are 0-5

## Running in production

Build a JAR:

```bash
mvn clean package
```

Run it:

```bash
java -jar target/product-api-1.0.0.jar
```

## Help!

If it breaks:
1. Check the console output first
2. Look at the ProductController code
3. Make sure Java and Maven are installed correctly
4. Check the port isn't already in use
```
GET /api/products?page=0&limit=10
```
Returns paginated list of products.

**Query Parameters:**
- `page` (optional): Page number, default 0
- `limit` (optional): Products per page, default 10

**Response:** 200 OK - List of products

---

### 2. Get Product by ID
```
GET /api/products/{productId}
```
Returns specific product details.

**Path Parameters:**
- `productId`: Product ID

**Response:** 
- 200 OK - Product object
- 404 Not Found - Product doesn't exist

---

### 3. Get Products by Category
```
GET /api/products/category/{category}
```
Returns all products in a specific category.

**Path Parameters:**
- `category`: Product category (e.g., Electronics, Clothing, Books)

**Response:** 200 OK - List of products in category

**Example Categories:**
- Electronics
- Clothing
- Books
- Home & Kitchen
- Sports & Outdoors

---

### 4. Get Products by Brand
```
GET /api/products/brand/{brand}
```
Returns all products from a specific brand.

**Path Parameters:**
- `brand`: Product brand (e.g., Apple, Samsung, Nike)

**Response:** 200 OK - List of products from brand

---

### 5. Search Products by Keyword
```
GET /api/products/search?keyword={keyword}
```
Searches products by name or description (case-insensitive).

**Query Parameters:**
- `keyword`: Search term

**Response:** 200 OK - List of matching products

**Example:**
- `?keyword=smartphone` - Searches for "smartphone" in name/description
- `?keyword=noise` - Finds noise-cancelling products

---

### 6. Get Products by Price Range
```
GET /api/products/price-range?min={min}&max={max}
```
Returns products within specified price range.

**Query Parameters:**
- `min`: Minimum price (inclusive)
- `max`: Maximum price (inclusive)

**Response:**
- 200 OK - List of products in price range
- 400 Bad Request - Invalid price range

**Example:**
- `?min=100&max=500` - Products between $100-$500
- `?min=0&max=1000` - All products up to $1000

---

### 7. Get In-Stock Products
```
GET /api/products/in-stock
```
Returns all products with stock quantity > 0.

**Response:** 200 OK - List of in-stock products

---

### 8. Add New Product
```
POST /api/products
Content-Type: application/json

{
  "name": "Product Name",
  "description": "Product description",
  "price": 99.99,
  "category": "Electronics",
  "stockQuantity": 50,
  "brand": "Brand Name"
}
```
Creates a new product in the catalog.

**Request Body:**
- `name`: Product name (required)
- `description`: Product description (required)
- `price`: Price in USD (required, must be ≥ 0)
- `category`: Product category (required)
- `stockQuantity`: Stock quantity (required, must be ≥ 0)
- `brand`: Product brand (required)

**Response:**
- 201 Created - Created product with auto-generated ID
- 400 Bad Request - Missing or invalid fields

---

### 9. Update Product Details
```
PUT /api/products/{productId}
Content-Type: application/json

{
  "name": "Updated Name",
  "description": "Updated description",
  "price": 149.99,
  "category": "Electronics",
  "stockQuantity": 75,
  "brand": "Updated Brand"
}
```
Updates all product details.

**Path Parameters:**
- `productId`: Product ID to update

**Request Body:** Complete or partial product object

**Response:**
- 200 OK - Updated product
- 404 Not Found - Product doesn't exist

---

### 10. Update Stock Quantity
```
PATCH /api/products/{productId}/stock?quantity={quantity}
```
Updates only the stock quantity of a product.

**Path Parameters:**
- `productId`: Product ID

**Query Parameters:**
- `quantity`: New stock quantity (must be ≥ 0)

**Response:**
- 200 OK - Updated product
- 400 Bad Request - Invalid quantity
- 404 Not Found - Product doesn't exist

**Example:**
- `PATCH /api/products/1/stock?quantity=100` - Set stock to 100
- `PATCH /api/products/1/stock?quantity=0` - Out of stock

---

### 11. Delete Product
```
DELETE /api/products/{productId}
```
Removes a product from the catalog.

**Path Parameters:**
- `productId`: Product ID to delete

**Response:**
- 204 No Content - Successful deletion
- 404 Not Found - Product doesn't exist

---

## Sample Products (Pre-loaded)

The application initializes with 10 diverse products:

| ID | Name | Price | Category | Brand | Stock |
|:--:|------|-------|----------|-------|-------|
| 1 | iPhone 15 Pro | $999.99 | Electronics | Apple | 45 |
| 2 | Samsung Galaxy S24 | $899.99 | Electronics | Samsung | 32 |
| 3 | Sony WH-1000XM5 | $399.99 | Electronics | Sony | 28 |
| 4 | Nike Air Max 90 | $129.99 | Clothing | Nike | 55 |
| 5 | Adidas Ultraboost 22 | $189.99 | Clothing | Adidas | 38 |
| 6 | Clean Code | $39.99 | Books | Prentice Hall | 67 |
| 7 | Design Patterns | $49.99 | Books | Addison-Wesley | 42 |
| 8 | KitchenAid Stand Mixer | $329.99 | Home & Kitchen | KitchenAid | 18 |
| 9 | Dyson V15 | $749.99 | Home & Kitchen | Dyson | 12 |
| 10 | GoPro Hero 12 | $499.99 | Sports & Outdoors | GoPro | 25 |

---

## Testing

Comprehensive testing guide available in `TESTING_GUIDE.md`.

**Test Coverage:**
- All 11 endpoints
- All search/filter functionalities
- Pagination with various parameters
- Error handling (404, 400)
- CRUD operations
- Edge cases (empty results, invalid inputs)

---

## HTTP Status Codes Used

| Code | Status | Usage |
|------|--------|-------|
| 200 | OK | Successful GET, PUT, PATCH requests |
| 201 | Created | Successful POST request |
| 204 | No Content | Successful DELETE request |
| 400 | Bad Request | Invalid parameters, negative values, missing fields |
| 404 | Not Found | Product ID doesn't exist |

---

## Example Requests (using cURL)

### Get all products
```bash
curl http://localhost:8080/api/products
```

### Get product by ID
```bash
curl http://localhost:8080/api/products/1
```

### Get products by category
```bash
curl http://localhost:8080/api/products/category/Electronics
```

### Search products
```bash
curl "http://localhost:8080/api/products/search?keyword=smartphone"
```

### Get products by price range
```bash
curl "http://localhost:8080/api/products/price-range?min=100&max=500"
```

### Add new product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "iPad Pro",
    "description": "Apple iPad Pro",
    "price": 1099.99,
    "category": "Electronics",
    "stockQuantity": 30,
    "brand": "Apple"
  }'
```

### Update product
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "iPhone 16 Pro",
    "price": 1199.99
  }'
```

### Update stock
```bash
curl -X PATCH "http://localhost:8080/api/products/1/stock?quantity=100"
```

### Delete product
```bash
curl -X DELETE http://localhost:8080/api/products/10
```

---

## Technology Stack

- **Framework:** Spring Boot 3.2.0
- **Language:** Java 21
- **Build Tool:** Maven
- **Database:** In-memory (ArrayList) - easily replaceable with JPA/Hibernate
- **Annotations:** Lombok for boilerplate reduction

---

## Configuration

### application.properties

```properties
spring.application.name=Product API
server.port=8080
spring.application.description=E-Commerce Product Catalog API
logging.level.com.product=DEBUG
```

Modify `server.port` to run on a different port if needed.

---

## Documentation Files

1. **README.md** - Project overview and API documentation (this file)
2. **TESTING_GUIDE.md** - Detailed testing instructions with examples
3. **pom.xml** - Maven dependencies and build configuration

---

## How the API Works

1. **In-Memory Storage:** Products are stored in an ArrayList (no database required)
2. **Auto-Increment IDs:** New products get auto-incremented IDs starting from 11
3. **Pagination:** Results can be paginated using page and limit parameters
4. **Search:** Keyword search performs case-insensitive matching on name and description
5. **Filtering:** Multiple filter options (category, brand, price, stock availability)
6. **Error Handling:** Appropriate HTTP status codes for success and failure scenarios

---

## Future Enhancements

- Database integration (SQL/NoSQL)
- Authentication and authorization
- Rate limiting
- Caching
- Logging and monitoring
- API versioning
- Input validation framework
- Unit and integration tests

---

## Support

For issues or questions, refer to:
- TESTING_GUIDE.md for test examples
- Application logs for debugging
- Spring Boot documentation: https://spring.io/projects/spring-boot

---

**Last Updated:** February 2026
**Version:** 1.0.0
