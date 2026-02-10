package com.userprofile.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * UserProfile Entity/Model Class
 * This class represents a user profile in the system
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfile {
    
    /**
     * Unique identifier for the user
     */
    private Long userId;
    
    /**
     * Username (unique identifier for login)
     */
    private String username;
    
    /**
     * Email address of the user
     */
    private String email;
    
    /**
     * Full name of the user
     */
    private String fullName;
    
    /**
     * Age of the user
     */
    private int age;
    
    /**
     * Country of residence
     */
    private String country;
    
    /**
     * User bio/biography
     */
    private String bio;
    
    /**
     * Active/inactive status of the user profile
     */
    private boolean active;
}
