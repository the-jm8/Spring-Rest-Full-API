# E-Commerce Product API - Testing Guide

## Overview
This document provides comprehensive testing instructions for the Product API endpoints. The API includes 11 endpoints with full CRUD operations and advanced search/filter capabilities.

---

## Sample Products (Pre-loaded in API)

The API initializes with 10 products across different categories, brands, and prices:

| ID | Name | Price | Category | Brand | Stock |
|---|---|---|---|---|---|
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

## Testing Instructions by Endpoint

### 1. GET /api/products - Get All Products (with Pagination)

**Tests:**
- **Without pagination parameters (default):**
  ```
  GET http://localhost:8080/api/products
  ```
  Expected: 200 OK with first 10 products

- **With pagination (page 0, limit 5):**
  ```
  GET http://localhost:8080/api/products?page=0&limit=5
  ```
  Expected: 200 OK with 5 products

- **With pagination (page 1, limit 3):**
  ```
  GET http://localhost:8080/api/products?page=1&limit=3
  ```
  Expected: 200 OK with next 3 products

- **Invalid pagination (negative page):**
  ```
  GET http://localhost:8080/api/products?page=-1&limit=10
  ```
  Expected: 400 Bad Request

---

### 2. GET /api/products/{productId} - Get Product by ID

**Tests:**
- **Valid product ID:**
  ```
  GET http://localhost:8080/api/products/1
  ```
  Expected: 200 OK with iPhone 15 Pro details

- **Valid product ID (another product):**
  ```
  GET http://localhost:8080/api/products/5
  ```
  Expected: 200 OK with Adidas Ultraboost 22 details

- **Non-existent product ID:**
  ```
  GET http://localhost:8080/api/products/999
  ```
  Expected: 404 Not Found with error message

---

### 3. GET /api/products/category/{category} - Get Products by Category

**Tests:**
- **Electronics category:**
  ```
  GET http://localhost:8080/api/products/category/Electronics
  ```
  Expected: 200 OK with 3 products (iPhone, Samsung, Sony)

- **Clothing category:**
  ```
  GET http://localhost:8080/api/products/category/Clothing
  ```
  Expected: 200 OK with 2 products (Nike, Adidas)

- **Books category:**
  ```
  GET http://localhost:8080/api/products/category/Books
  ```
  Expected: 200 OK with 2 products

- **Home & Kitchen category:**
  ```
  GET http://localhost:8080/api/products/category/Home%20&%20Kitchen
  ```
  Expected: 200 OK with 2 products (Mixer, Vacuum)

- **Sports & Outdoors category:**
  ```
  GET http://localhost:8080/api/products/category/Sports%20&%20Outdoors
  ```
  Expected: 200 OK with 1 product (GoPro)

- **Non-existent category:**
  ```
  GET http://localhost:8080/api/products/category/Furniture
  ```
  Expected: 200 OK with empty array

---

### 4. GET /api/products/brand/{brand} - Get Products by Brand

**Tests:**
- **Apple brand:**
  ```
  GET http://localhost:8080/api/products/brand/Apple
  ```
  Expected: 200 OK with 1 product (iPhone)

- **Samsung brand:**
  ```
  GET http://localhost:8080/api/products/brand/Samsung
  ```
  Expected: 200 OK with 1 product

- **Nike brand:**
  ```
  GET http://localhost:8080/api/products/brand/Nike
  ```
  Expected: 200 OK with 1 product

- **Sony brand:**
  ```
  GET http://localhost:8080/api/products/brand/Sony
  ```
  Expected: 200 OK with 1 product

- **Multiple products same brand:**
  ```
  GET http://localhost:8080/api/products/brand/Adidas
  ```
  Expected: 200 OK with Adidas products

---

### 5. GET /api/products/search - Search Products by Keyword

**Tests:**
- **Search by name (smartphone):**
  ```
  GET http://localhost:8080/api/products/search?keyword=smartphone
  ```
  Expected: 200 OK with iPhone and Samsung products

- **Search by description (noise-cancelling):**
  ```
  GET http://localhost:8080/api/products/search?keyword=noise-cancelling
  ```
  Expected: 200 OK with Sony headphones

- **Search by partial name (air):**
  ```
  GET http://localhost:8080/api/products/search?keyword=air
  ```
  Expected: 200 OK with Nike Air Max 90

- **Case-insensitive search:**
  ```
  GET http://localhost:8080/api/products/search?keyword=IPHONE
  ```
  Expected: 200 OK with iPhone 15 Pro

- **Search with no results:**
  ```
  GET http://localhost:8080/api/products/search?keyword=nonexistent
  ```
  Expected: 200 OK with empty array

---

### 6. GET /api/products/price-range - Get Products Within Price Range

**Tests:**
- **Low price range ($0-$200):**
  ```
  GET http://localhost:8080/api/products/price-range?min=0&max=200
  ```
  Expected: 200 OK with products: Nike, Adidas, Sony, Books

- **Mid price range ($300-$500):**
  ```
  GET http://localhost:8080/api/products/price-range?min=300&max=500
  ```
  Expected: 200 OK with products: KitchenAid, GoPro

- **High price range ($800-$1000):**
  ```
  GET http://localhost:8080/api/products/price-range?min=800&max=1000
  ```
  Expected: 200 OK with products: iPhone, Samsung

- **Exact price ($49.99):**
  ```
  GET http://localhost:8080/api/products/price-range?min=49.99&max=49.99
  ```
  Expected: 200 OK with Design Patterns book

- **Invalid range (min > max):**
  ```
  GET http://localhost:8080/api/products/price-range?min=1000&max=100
  ```
  Expected: 400 Bad Request

- **Negative minimum price:**
  ```
  GET http://localhost:8080/api/products/price-range?min=-100&max=500
  ```
  Expected: 400 Bad Request

---

### 7. GET /api/products/in-stock - Get Products with Stock > 0

**Tests:**
- **Get all in-stock products:**
  ```
  GET http://localhost:8080/api/products/in-stock
  ```
  Expected: 200 OK with all 10 products (all have stock > 0)

- **Response validation:**
  - All returned products should have stockQuantity > 0
  - Sony headphones should include (stockQuantity: 28)
  - Dyson vacuum should include (stockQuantity: 12)

---

### 8. POST /api/products - Add New Product

**Tests:**
- **Add valid product:**
  ```
  POST http://localhost:8080/api/products
  Content-Type: application/json
  
  {
    "name": "iPad Pro 12.9",
    "description": "12.9-inch iPad with M4 chip",
    "price": 1099.99,
    "category": "Electronics",
    "stockQuantity": 30,
    "brand": "Apple"
  }
  ```
  Expected: 201 Created with auto-generated ID (11)

- **Add another product (different category):**
  ```
  POST http://localhost:8080/api/products
  Content-Type: application/json
  
  {
    "name": "Winter Jacket",
    "description": "Waterproof insulated winter jacket",
    "price": 199.99,
    "category": "Clothing",
    "stockQuantity": 40,
    "brand": "The North Face"
  }
  ```
  Expected: 201 Created with auto-generated ID (12)

- **Missing required field (name):**
  ```
  POST http://localhost:8080/api/products
  Content-Type: application/json
  
  {
    "description": "Missing name",
    "price": 99.99,
    "category": "Electronics",
    "stockQuantity": 20,
    "brand": "Generic"
  }
  ```
  Expected: 400 Bad Request

- **Invalid price (negative):**
  ```
  POST http://localhost:8080/api/products
  Content-Type: application/json
  
  {
    "name": "Invalid Product",
    "description": "Has negative price",
    "price": -50.00,
    "category": "Electronics",
    "stockQuantity": 20,
    "brand": "Generic"
  }
  ```
  Expected: 400 Bad Request

- **Missing brand field:**
  ```
  POST http://localhost:8080/api/products
  Content-Type: application/json
  
  {
    "name": "No Brand Product",
    "description": "Missing brand",
    "price": 99.99,
    "category": "Electronics",
    "stockQuantity": 20
  }
  ```
  Expected: 400 Bad Request

---

### 9. PUT /api/products/{productId} - Update Product Details

**Tests:**
- **Update existing product (full update):**
  ```
  PUT http://localhost:8080/api/products/1
  Content-Type: application/json
  
  {
    "name": "iPhone 16 Pro",
    "description": "Next generation iPhone",
    "price": 1099.99,
    "category": "Electronics",
    "stockQuantity": 50,
    "brand": "Apple"
  }
  ```
  Expected: 200 OK with updated product

- **Partial update (only name and price):**
  ```
  PUT http://localhost:8080/api/products/4
  Content-Type: application/json
  
  {
    "name": "Nike Air Max 2024",
    "price": 149.99
  }
  ```
  Expected: 200 OK with partially updated product

- **Update non-existent product:**
  ```
  PUT http://localhost:8080/api/products/999
  Content-Type: application/json
  
  {
    "name": "Fake Product",
    "price": 99.99
  }
  ```
  Expected: 404 Not Found

---

### 10. PATCH /api/products/{productId}/stock - Update Stock Quantity

**Tests:**
- **Update stock to 100:**
  ```
  PATCH http://localhost:8080/api/products/1/stock?quantity=100
  ```
  Expected: 200 OK with updated product (stockQuantity: 100)

- **Update stock to 0:**
  ```
  PATCH http://localhost:8080/api/products/9/stock?quantity=0
  ```
  Expected: 200 OK with updated product (stockQuantity: 0)

- **Update stock for non-existent product:**
  ```
  PATCH http://localhost:8080/api/products/999/stock?quantity=50
  ```
  Expected: 404 Not Found

- **Negative stock quantity:**
  ```
  PATCH http://localhost:8080/api/products/1/stock?quantity=-10
  ```
  Expected: 400 Bad Request

- **Verify product no longer in-stock:**
  ```
  PATCH http://localhost:8080/api/products/9/stock?quantity=0
  GET http://localhost:8080/api/products/in-stock
  ```
  Expected: Dyson V15 (ID 9) should NOT appear in results

---

### 11. DELETE /api/products/{productId} - Delete Product

**Tests:**
- **Delete existing product:**
  ```
  DELETE http://localhost:8080/api/products/10
  ```
  Expected: 204 No Content

- **Verify deletion:**
  ```
  GET http://localhost:8080/api/products/10
  ```
  Expected: 404 Not Found (product no longer exists)

- **Delete non-existent product:**
  ```
  DELETE http://localhost:8080/api/products/999
  ```
  Expected: 404 Not Found

- **Delete and verify count:**
  ```
  DELETE http://localhost:8080/api/products/1
  GET http://localhost:8080/api/products
  ```
  Expected: Total products reduced by 1

---

## HTTP Status Code Coverage

✅ **2xx Success Codes:**
- `200 OK` - Successful GET, PUT, PATCH requests
- `201 Created` - Successful POST request
- `204 No Content` - Successful DELETE request

✅ **4xx Client Error Codes:**
- `400 Bad Request` - Invalid parameters, missing fields, negative prices/quantities
- `404 Not Found` - Product doesn't exist

---

## Testing Summary

**Total Endpoints Tested:** 11
**Search/Filter Functionalities Tested:**
- ✅ Pagination
- ✅ Category filtering
- ✅ Brand filtering
- ✅ Keyword search (name & description)
- ✅ Price range filtering
- ✅ Stock availability filtering

**CRUD Operations:**
- ✅ Create (POST)
- ✅ Read (GET)
- ✅ Update (PUT)
- ✅ Partial Update (PATCH)
- ✅ Delete (DELETE)

**Sample Data Includes:**
- ✅ 10+ products with different categories
- ✅ 10+ products with different brands
- ✅ Products with varying prices ($39.99 - $999.99)
- ✅ Products with different stock quantities (12-67)

---

## Running the Application

1. Navigate to ProductAPI folder:
   ```
   cd C:\Users\user\OneDrive\Desktop\WebAssign\ProductAPI
   ```

2. Build the project:
   ```
   mvn clean install
   ```

3. Run the application:
   ```
   mvn spring-boot:run
   ```

4. The API will start at: `http://localhost:8080/api/products`

---

## API Base URL
```
http://localhost:8080/api/products
```

## Tools for Testing
- **Postman** - Import requests and test all endpoints
- **cURL** - Command-line testing
- **VS Code REST Client** - Inline HTTP client
- **Thunder Client** - VS Code extension
