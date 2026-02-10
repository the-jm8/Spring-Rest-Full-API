package com.product.controller;

import com.product.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * ProductController - REST API endpoints for product management
 * Handles all HTTP requests related to product catalog management
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    // In-memory storage for products (instead of database)
    // In a real application, this would be replaced with a database and repository
    private List<Product> products = new ArrayList<>();
    private Long nextId = 11L;

    /**
     * Constructor - Initialize with 10+ sample products with different categories, brands, and prices
     */
    public ProductController() {
        // Electronics category
        products.add(new Product(1L, "iPhone 15 Pro", "Latest Apple smartphone with advanced camera system", 999.99, "Electronics", 45, "Apple"));
        products.add(new Product(2L, "Samsung Galaxy S24", "Premium Android smartphone with AI features", 899.99, "Electronics", 32, "Samsung"));
        products.add(new Product(3L, "Sony WH-1000XM5", "Premium noise-cancelling wireless headphones", 399.99, "Electronics", 28, "Sony"));
        
        // Clothing category
        products.add(new Product(4L, "Nike Air Max 90", "Classic cushioned running shoes", 129.99, "Clothing", 55, "Nike"));
        products.add(new Product(5L, "Adidas Ultraboost 22", "High-performance training running shoes", 189.99, "Clothing", 38, "Adidas"));
        
        // Books category
        products.add(new Product(6L, "Clean Code", "A Handbook of Agile Software Craftsmanship", 39.99, "Books", 67, "Prentice Hall"));
        products.add(new Product(7L, "Design Patterns", "Elements of Reusable Object-Oriented Software", 49.99, "Books", 42, "Addison-Wesley"));
        
        // Home & Kitchen category
        products.add(new Product(8L, "KitchenAid Stand Mixer", "Professional-grade stand mixer for baking", 329.99, "Home & Kitchen", 18, "KitchenAid"));
        products.add(new Product(9L, "Dyson V15", "Cordless vacuum cleaner with HEPA filter", 749.99, "Home & Kitchen", 12, "Dyson"));
        
        // Sports & Outdoors category
        products.add(new Product(10L, "GoPro Hero 12", "Action camera for sports and adventure", 499.99, "Sports & Outdoors", 25, "GoPro"));
    }

    /**
     * GET /api/products
     * Retrieves all products with optional pagination
     * 
     * @param page the page number (0-indexed, default: 0)
     * @param limit the number of products per page (default: 10)
     * @return ResponseEntity with list of products and HTTP 200 (OK)
     * 
     * Example: GET /api/products?page=0&limit=5
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {
        
        // Validate pagination parameters
        if (page < 0 || limit <= 0) {
            return ResponseEntity.badRequest().build();
        }

        int startIndex = page * limit;
        
        // Return paginated results
        List<Product> paginatedProducts = products.stream()
                .skip(startIndex)
                .limit(limit)
                .collect(Collectors.toList());

        return ResponseEntity.ok(paginatedProducts);
    }

    /**
     * GET /api/products/{productId}
     * Retrieves a specific product by its ID
     * 
     * @param productId the product ID to search for
     * @return ResponseEntity with product if found (200 OK), or 404 NOT FOUND if not found
     * 
     * Example: GET /api/products/1
     */
    @GetMapping("/{productId}")
    public ResponseEntity<?> getProductById(@PathVariable Long productId) {
        Optional<Product> product = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();

        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Product not found with id: " + productId);
        }
    }

    /**
     * GET /api/products/category/{category}
     * Retrieves all products in a specific category
     * 
     * @param category the product category to filter by
     * @return ResponseEntity with list of matching products and HTTP 200 (OK)
     * 
     * Example: GET /api/products/category/Electronics
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        List<Product> result = products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    /**
     * GET /api/products/brand/{brand}
     * Retrieves all products from a specific brand
     * 
     * @param brand the product brand to filter by
     * @return ResponseEntity with list of matching products and HTTP 200 (OK)
     * 
     * Example: GET /api/products/brand/Apple
     */
    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<Product>> getProductsByBrand(@PathVariable String brand) {
        List<Product> result = products.stream()
                .filter(p -> p.getBrand().equalsIgnoreCase(brand))
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    /**
     * GET /api/products/search
     * Searches for products by keyword in name or description (case-insensitive)
     * 
     * @param keyword the search keyword to filter products
     * @return ResponseEntity with list of matching products and HTTP 200 (OK)
     * 
     * Example: GET /api/products/search?keyword=smartphone
     */
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {
        List<Product> result = products.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                        p.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    /**
     * GET /api/products/price-range
     * Retrieves all products within a specified price range
     * 
     * @param min the minimum price filter (inclusive)
     * @param max the maximum price filter (inclusive)
     * @return ResponseEntity with list of matching products and HTTP 200 (OK)
     * 
     * Example: GET /api/products/price-range?min=100&max=500
     */
    @GetMapping("/price-range")
    public ResponseEntity<?> getProductsByPriceRange(
            @RequestParam Double min,
            @RequestParam Double max) {
        
        // Validate price range
        if (min < 0 || max < 0 || min > max) {
            return ResponseEntity.badRequest()
                    .body("Invalid price range. Min must be >= 0 and <= max");
        }

        List<Product> result = products.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    /**
     * GET /api/products/in-stock
     * Retrieves all products that are currently in stock (stockQuantity > 0)
     * 
     * @return ResponseEntity with list of in-stock products and HTTP 200 (OK)
     * 
     * Example: GET /api/products/in-stock
     */
    @GetMapping("/in-stock")
    public ResponseEntity<List<Product>> getInStockProducts() {
        List<Product> result = products.stream()
                .filter(p -> p.getStockQuantity() > 0)
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    /**
     * POST /api/products
     * Adds a new product to the catalog
     * 
     * @param product the product object sent in request body
     * @return ResponseEntity with created product and HTTP 201 (CREATED)
     * 
     * Example Request:
     * {
     *   "name": "New Product",
     *   "description": "Product description",
     *   "price": 99.99,
     *   "category": "Electronics",
     *   "stockQuantity": 50,
     *   "brand": "BrandName"
     * }
     */
    @PostMapping
    public ResponseEntity<?> addProduct(@RequestBody Product product) {
        // Validate required fields
        if (product.getName() == null || product.getName().trim().isEmpty() ||
            product.getPrice() == null || product.getPrice() < 0 ||
            product.getCategory() == null || product.getCategory().trim().isEmpty() ||
            product.getBrand() == null || product.getBrand().trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Missing or invalid required fields: name, price, category, brand");
        }

        // Assign auto-incremented ID
        product.setProductId(nextId++);
        
        // Add product to collection
        products.add(product);
        
        // Return 201 CREATED with the newly created product
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    /**
     * PUT /api/products/{productId}
     * Updates an existing product's details
     * 
     * @param productId the product ID to update
     * @param updatedProduct the updated product object sent in request body
     * @return ResponseEntity with updated product and HTTP 200 (OK), or 404 NOT FOUND
     * 
     * Example Request:
     * {
     *   "name": "Updated Product Name",
     *   "description": "Updated description",
     *   "price": 149.99,
     *   "category": "Electronics",
     *   "stockQuantity": 75,
     *   "brand": "UpdatedBrand"
     * }
     */
    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(@PathVariable Long productId, @RequestBody Product updatedProduct) {
        Optional<Product> existingProduct = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();

        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();
            
            // Update all fields
            if (updatedProduct.getName() != null) product.setName(updatedProduct.getName());
            if (updatedProduct.getDescription() != null) product.setDescription(updatedProduct.getDescription());
            if (updatedProduct.getPrice() != null) product.setPrice(updatedProduct.getPrice());
            if (updatedProduct.getCategory() != null) product.setCategory(updatedProduct.getCategory());
            if (updatedProduct.getStockQuantity() > 0) product.setStockQuantity(updatedProduct.getStockQuantity());
            if (updatedProduct.getBrand() != null) product.setBrand(updatedProduct.getBrand());
            
            // Return 200 OK with updated product
            return ResponseEntity.ok(product);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Product not found with id: " + productId);
        }
    }

    /**
     * PATCH /api/products/{productId}/stock
     * Updates the stock quantity of a product
     * 
     * @param productId the product ID to update
     * @param quantity the new stock quantity
     * @return ResponseEntity with updated product and HTTP 200 (OK), or 404 NOT FOUND
     * 
     * Example: PATCH /api/products/1/stock?quantity=100
     */
    @PatchMapping("/{productId}/stock")
    public ResponseEntity<?> updateStock(@PathVariable Long productId, @RequestParam int quantity) {
        // Validate quantity
        if (quantity < 0) {
            return ResponseEntity.badRequest()
                    .body("Stock quantity cannot be negative");
        }

        Optional<Product> product = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();

        if (product.isPresent()) {
            product.get().setStockQuantity(quantity);
            return ResponseEntity.ok(product.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Product not found with id: " + productId);
        }
    }

    /**
     * DELETE /api/products/{productId}
     * Deletes a product from the catalog by ID
     * 
     * @param productId the product ID to delete
     * @return ResponseEntity with 204 (NO CONTENT) if successful, 404 NOT FOUND if not found
     * 
     * Example: DELETE /api/products/1
     */
    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long productId) {
        Optional<Product> product = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();

        if (product.isPresent()) {
            products.remove(product.get());
            // Return 204 NO CONTENT (successful deletion)
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Product not found with id: " + productId);
        }
    }
}
