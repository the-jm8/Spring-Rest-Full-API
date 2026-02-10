package com.userprofile.controller;

import com.userprofile.dto.ApiResponse;
import com.userprofile.model.UserProfile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * UserProfileController - REST API endpoints for user profile management
 * All responses are wrapped in ApiResponse for consistent response format
 */
@RestController
@RequestMapping("/api/users")
public class UserProfileController {

    // In-memory storage for user profiles
    private List<UserProfile> users = new ArrayList<>();
    private Long nextId = 11L;

    /**
     * Constructor - Initialize with sample user profiles
     */
    public UserProfileController() {
        // Create 10 sample user profiles with diverse data
        users.add(new UserProfile(1L, "john_doe", "john@example.com", "John Doe", 28, "USA", "Software engineer passion about Java", true));
        users.add(new UserProfile(2L, "jane_smith", "jane@example.com", "Jane Smith", 32, "Canada", "Product manager with 5+ years experience", true));
        users.add(new UserProfile(3L, "carlos_silva", "carlos@example.com", "Carlos Silva", 25, "Brazil", "Frontend developer specializing in React", true));
        users.add(new UserProfile(4L, "emma_wilson", "emma@example.com", "Emma Wilson", 29, "UK", "Data scientist and machine learning enthusiast", true));
        users.add(new UserProfile(5L, "alex_mueller", "alex@example.com", "Alex Mueller", 35, "Germany", "DevOps engineer with cloud expertise", false));
        users.add(new UserProfile(6L, "sophia_garcia", "sophia@example.com", "Sophia Garcia", 26, "Spain", "UX designer focused on user experience", true));
        users.add(new UserProfile(7L, "marco_rossi", "marco@example.com", "Marco Rossi", 31, "Italy", "Full stack developer passionate about innovation", true));
        users.add(new UserProfile(8L, "yuki_tanaka", "yuki@example.com", "Yuki Tanaka", 24, "Japan", "Mobile app developer enthusiast", true));
        users.add(new UserProfile(9L, "paris_kong", "paris@example.com", "Paris Kong", 27, "Hong Kong", "Cloud architect and DevOps specialist", false));
        users.add(new UserProfile(10L, "anna_mueller", "anna@example.com", "Anna Mueller", 30, "Germany", "Business analyst and project manager", true));
    }

    /**
     * GET /api/users
     * Retrieves all user profiles
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserProfile>>> getAllUsers() {
        return ResponseEntity.ok(
            ApiResponse.success("Total " + users.size() + " users retrieved successfully", users)
        );
    }

    /**
     * GET /api/users/{userId}
     * Retrieves a specific user profile by ID
     */
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<?>> getUserById(@PathVariable Long userId) {
        Optional<UserProfile> user = users.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();

        if (user.isPresent()) {
            return ResponseEntity.ok(
                ApiResponse.success("User profile retrieved successfully", user.get())
            );
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User not found with id: " + userId));
        }
    }

    /**
     * GET /api/users/search/username/{username}
     * Searches for a user by username
     */
    @GetMapping("/search/username/{username}")
    public ResponseEntity<ApiResponse<?>> searchByUsername(@PathVariable String username) {
        Optional<UserProfile> user = users.stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst();

        if (user.isPresent()) {
            return ResponseEntity.ok(
                ApiResponse.success("User found by username", user.get())
            );
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User not found with username: " + username));
        }
    }

    /**
     * GET /api/users/search/country/{country}
     * Searches for users by country
     */
    @GetMapping("/search/country/{country}")
    public ResponseEntity<ApiResponse<List<UserProfile>>> searchByCountry(@PathVariable String country) {
        List<UserProfile> result = users.stream()
                .filter(u -> u.getCountry().equalsIgnoreCase(country))
                .collect(Collectors.toList());

        return ResponseEntity.ok(
            ApiResponse.success("Found " + result.size() + " users from " + country, result)
        );
    }

    /**
     * GET /api/users/search/age-range
     * Searches for users within an age range
     * @param minAge minimum age (inclusive)
     * @param maxAge maximum age (inclusive)
     */
    @GetMapping("/search/age-range")
    public ResponseEntity<ApiResponse<?>> searchByAgeRange(
            @RequestParam int minAge,
            @RequestParam int maxAge) {
        
        // Validate age range
        if (minAge < 0 || maxAge < 0 || minAge > maxAge) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Invalid age range. Min must be >= 0 and <= max"));
        }

        List<UserProfile> result = users.stream()
                .filter(u -> u.getAge() >= minAge && u.getAge() <= maxAge)
                .collect(Collectors.toList());

        return ResponseEntity.ok(
            ApiResponse.success("Found " + result.size() + " users in age range " + minAge + "-" + maxAge, result)
        );
    }

    /**
     * GET /api/users/search/active
     * Gets all active users
     */
    @GetMapping("/search/active")
    public ResponseEntity<ApiResponse<List<UserProfile>>> getActiveUsers() {
        List<UserProfile> result = users.stream()
                .filter(UserProfile::isActive)
                .collect(Collectors.toList());

        return ResponseEntity.ok(
            ApiResponse.success("Found " + result.size() + " active users", result)
        );
    }

    /**
     * GET /api/users/search/inactive
     * Gets all inactive users
     */
    @GetMapping("/search/inactive")
    public ResponseEntity<ApiResponse<List<UserProfile>>> getInactiveUsers() {
        List<UserProfile> result = users.stream()
                .filter(u -> !u.isActive())
                .collect(Collectors.toList());

        return ResponseEntity.ok(
            ApiResponse.success("Found " + result.size() + " inactive users", result)
        );
    }

    /**
     * POST /api/users
     * Creates a new user profile
     */
    @PostMapping
    public ResponseEntity<ApiResponse<?>> createUser(@RequestBody UserProfile user) {
        // Validate required fields
        if (user.getUsername() == null || user.getUsername().trim().isEmpty() ||
            user.getEmail() == null || user.getEmail().trim().isEmpty() ||
            user.getFullName() == null || user.getFullName().trim().isEmpty() ||
            user.getCountry() == null || user.getCountry().trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Missing required fields: username, email, fullName, country"));
        }

        // Validate email format
        if (!user.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Invalid email format"));
        }

        // Validate age
        if (user.getAge() < 13 || user.getAge() > 120) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Age must be between 13 and 120"));
        }

        // Check if username already exists
        if (users.stream().anyMatch(u -> u.getUsername().equalsIgnoreCase(user.getUsername()))) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Username already exists: " + user.getUsername()));
        }

        // Assign auto-incremented ID
        user.setUserId(nextId++);
        user.setActive(true); // New users are active by default
        
        users.add(user);
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User profile created successfully", user));
    }

    /**
     * PUT /api/users/{userId}
     * Updates an existing user profile
     */
    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<?>> updateUser(@PathVariable Long userId, @RequestBody UserProfile updatedUser) {
        Optional<UserProfile> existingUser = users.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();

        if (existingUser.isPresent()) {
            UserProfile user = existingUser.get();
            
            // Update fields
            if (updatedUser.getUsername() != null) user.setUsername(updatedUser.getUsername());
            if (updatedUser.getEmail() != null) user.setEmail(updatedUser.getEmail());
            if (updatedUser.getFullName() != null) user.setFullName(updatedUser.getFullName());
            if (updatedUser.getAge() > 0) user.setAge(updatedUser.getAge());
            if (updatedUser.getCountry() != null) user.setCountry(updatedUser.getCountry());
            if (updatedUser.getBio() != null) user.setBio(updatedUser.getBio());
            
            return ResponseEntity.ok(
                ApiResponse.success("User profile updated successfully", user)
            );
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User not found with id: " + userId));
        }
    }

    /**
     * PATCH /api/users/{userId}/activate
     * Activates a user profile
     */
    @PatchMapping("/{userId}/activate")
    public ResponseEntity<ApiResponse<?>> activateUser(@PathVariable Long userId) {
        Optional<UserProfile> user = users.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();

        if (user.isPresent()) {
            user.get().setActive(true);
            return ResponseEntity.ok(
                ApiResponse.success("User profile activated successfully", user.get())
            );
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User not found with id: " + userId));
        }
    }

    /**
     * PATCH /api/users/{userId}/deactivate
     * Deactivates a user profile
     */
    @PatchMapping("/{userId}/deactivate")
    public ResponseEntity<ApiResponse<?>> deactivateUser(@PathVariable Long userId) {
        Optional<UserProfile> user = users.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();

        if (user.isPresent()) {
            user.get().setActive(false);
            return ResponseEntity.ok(
                ApiResponse.success("User profile deactivated successfully", user.get())
            );
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User not found with id: " + userId));
        }
    }

    /**
     * DELETE /api/users/{userId}
     * Deletes a user profile
     */
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<?>> deleteUser(@PathVariable Long userId) {
        Optional<UserProfile> user = users.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();

        if (user.isPresent()) {
            users.remove(user.get());
            return ResponseEntity.ok(
                ApiResponse.success("User profile deleted successfully", null)
            );
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User not found with id: " + userId));
        }
    }
}
