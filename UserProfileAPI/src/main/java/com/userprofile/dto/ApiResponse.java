package com.userprofile.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ApiResponse - Generic response wrapper for all API responses
 * Wraps API responses with success status, message, and data
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    
    /**
     * Indicates if the API call was successful
     */
    private boolean success;
    
    /**
     * Message describing the result of the API call
     */
    private String message;
    
    /**
     * The actual data/result of the API call
     */
    private T data;
    
    /**
     * Constructor for success responses
     */
    public ApiResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
        this.data = null;
    }
    
    /**
     * Constructor for success responses with data
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data);
    }
    
    /**
     * Constructor for error responses
     */
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null);
    }
}
