package com.product.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Product Entity/Model Class
 * This class represents a product in the e-commerce system with all required attributes.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    
    /**
     * Unique identifier for the product
     */
    private Long productId;
    
    /**
     * Name of the product
     */
    private String name;
    
    /**
     * Detailed description of the product
     */
    private String description;
    
    /**
     * Price of the product in USD
     */
    private Double price;
    
    /**
     * Category of the product (e.g., Electronics, Clothing, Books)
     */
    private String category;
    
    /**
     * Current stock quantity of the product
     */
    private int stockQuantity;
    
    /**
     * Brand/manufacturer of the product
     */
    private String brand;
}
