package com.restaurant.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * MenuItem Entity/Model Class
 * Represents a menu item in the restaurant management system
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuItem {
    
    /**
     * Unique identifier for the menu item
     */
    private Long id;
    
    /**
     * Name of the menu item
     */
    private String name;
    
    /**
     * Description of the menu item
     */
    private String description;
    
    /**
     * Price of the menu item
     */
    private Double price;
    
    /**
     * Category of the menu item (Appetizer, Main Course, Dessert, Beverage)
     */
    private String category;
    
    /**
     * Availability status of the menu item
     */
    private Boolean available;
}
