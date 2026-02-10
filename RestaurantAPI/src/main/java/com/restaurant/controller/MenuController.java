package com.restaurant.controller;

import com.restaurant.model.MenuItem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * MenuController - REST API endpoints for menu management
 * Handles all HTTP requests related to restaurant menu items
 */
@RestController
@RequestMapping("/api/menu")
public class MenuController {

    // In-memory storage for menu items
    // In a real application, this would be replaced with a database and repository
    private List<MenuItem> menuItems = new ArrayList<>();
    private Long nextItemId = 9L;

    /**
     * Constructor - Initialize with 8 sample menu items across all categories
     */
    public MenuController() {
        // APPETIZERS
        menuItems.add(new MenuItem(1L, "Spring Rolls", "Vietnamese spring rolls with shrimp and vegetables, served with sweet chili sauce", 6.99, "Appetizer", true));
        menuItems.add(new MenuItem(2L, "Bruschetta", "Toasted bread with tomato, garlic, basil, and olive oil", 5.49, "Appetizer", true));
        
        // MAIN COURSES
        menuItems.add(new MenuItem(3L, "Grilled Salmon", "Fresh Atlantic salmon fillet with lemon butter sauce, served with roasted vegetables", 18.99, "Main Course", true));
        menuItems.add(new MenuItem(4L, "Ribeye Steak", "Premium 12oz ribeye steak, cooked to perfection, served with mashed potatoes", 24.99, "Main Course", true));
        menuItems.add(new MenuItem(5L, "Chicken Parmesan", "Breaded chicken breast with marinara sauce and melted mozzarella, served with pasta", 14.99, "Main Course", false));
        
        // DESSERTS
        menuItems.add(new MenuItem(6L, "Chocolate Lava Cake", "Warm chocolate cake with molten center, served with vanilla ice cream", 7.99, "Dessert", true));
        menuItems.add(new MenuItem(7L, "Cheesecake", "New York style cheesecake with fresh berry compote", 6.49, "Dessert", true));
        
        // BEVERAGES
        menuItems.add(new MenuItem(8L, "Iced Coffee", "Cold brew coffee with ice and choice of milk", 3.49, "Beverage", true));
    }

    /**
     * GET /api/menu
     * Retrieves all menu items
     * 
     * @return ResponseEntity with list of all menu items and HTTP 200 (OK)
     */
    @GetMapping
    public ResponseEntity<List<MenuItem>> getAllMenuItems() {
        return ResponseEntity.ok(menuItems);
    }

    /**
     * GET /api/menu/{id}
     * Retrieves a specific menu item by its ID
     * 
     * @param id the menu item ID to search for
     * @return ResponseEntity with menu item if found (200 OK), or 404 NOT FOUND if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getMenuItemById(@PathVariable Long id) {
        Optional<MenuItem> item = menuItems.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst();

        if (item.isPresent()) {
            return ResponseEntity.ok(item.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Menu item not found with ID: " + id);
        }
    }

    /**
     * GET /api/menu/category/{category}
     * Retrieves all menu items in a specific category
     * 
     * @param category the category to filter by (e.g., "Appetizer", "Main Course", "Dessert", "Beverage")
     * @return ResponseEntity with list of items in the category and HTTP 200 (OK)
     * 
     * Example Request: GET /api/menu/category/Main%20Course
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<MenuItem>> getItemsByCategory(@PathVariable String category) {
        List<MenuItem> result = menuItems.stream()
                .filter(m -> m.getCategory().equalsIgnoreCase(category))
                .toList();

        return ResponseEntity.ok(result);
    }

    /**
     * GET /api/menu/available?available=true
     * Retrieves only available menu items
     * 
     * @param available the availability filter (true/false)
     * @return ResponseEntity with list of available items and HTTP 200 (OK)
     * 
     * Example Request: GET /api/menu/available?available=true
     */
    @GetMapping("/available")
    public ResponseEntity<List<MenuItem>> getAvailableItems(@RequestParam Boolean available) {
        List<MenuItem> result = menuItems.stream()
                .filter(m -> m.getAvailable().equals(available))
                .toList();

        return ResponseEntity.ok(result);
    }

    /**
     * GET /api/menu/search?name={name}
     * Searches menu items by name (case-insensitive partial match)
     * 
     * @param name the name or partial name to search for
     * @return ResponseEntity with list of matching items and HTTP 200 (OK)
     * 
     * Example Request: GET /api/menu/search?name=salmon
     */
    @GetMapping("/search")
    public ResponseEntity<List<MenuItem>> searchByName(@RequestParam String name) {
        List<MenuItem> result = menuItems.stream()
                .filter(m -> m.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();

        return ResponseEntity.ok(result);
    }

    /**
     * POST /api/menu
     * Adds a new menu item to the restaurant
     * 
     * @param item the menu item object to add
     * @return ResponseEntity with created item and HTTP 201 (CREATED)
     * 
     * Example Request:
     * {
     *   "name": "Margherita Pizza",
     *   "description": "Traditional pizza with tomato, mozzarella, and basil",
     *   "price": 11.99,
     *   "category": "Main Course",
     *   "available": true
     * }
     */
    @PostMapping
    public ResponseEntity<MenuItem> addMenuItem(@RequestBody MenuItem item) {
        // Assign auto-incremented ID
        item.setId(nextItemId++);
        
        // Add item to menu
        menuItems.add(item);
        
        // Return 201 CREATED with the newly added item
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    /**
     * PUT /api/menu/{id}/availability
     * Toggles the availability status of a menu item
     * 
     * @param id the ID of the menu item to toggle
     * @return ResponseEntity with updated item (200 OK) if successful, or 404 NOT FOUND if not found
     * 
     * Example Success Response (200):
     * {
     *   "id": 5,
     *   "name": "Chicken Parmesan",
     *   "description": "Breaded chicken breast with marinara sauce and melted mozzarella, served with pasta",
     *   "price": 14.99,
     *   "category": "Main Course",
     *   "available": true
     * }
     */
    @PutMapping("/{id}/availability")
    public ResponseEntity<?> toggleAvailability(@PathVariable Long id) {
        Optional<MenuItem> item = menuItems.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst();

        if (item.isPresent()) {
            MenuItem menuItem = item.get();
            // Toggle availability
            menuItem.setAvailable(!menuItem.getAvailable());
            return ResponseEntity.ok(menuItem);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Menu item not found with ID: " + id);
        }
    }

    /**
     * DELETE /api/menu/{id}
     * Removes a menu item from the restaurant menu
     * 
     * @param id the ID of the menu item to delete
     * @return ResponseEntity with 204 (NO CONTENT) if successful, or 404 NOT FOUND if not found
     * 
     * Example Success Response (204):
     * (No content in response body)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMenuItem(@PathVariable Long id) {
        Optional<MenuItem> item = menuItems.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst();

        if (item.isPresent()) {
            menuItems.remove(item.get());
            // Return 204 NO CONTENT (successful deletion)
            return ResponseEntity.noContent().build();
        } else {
            // Return 404 NOT FOUND if item doesn't exist
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Menu item not found with ID: " + id);
        }
    }
}
