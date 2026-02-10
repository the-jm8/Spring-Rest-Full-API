package com.task.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Task Entity/Model Class
 * This class represents a task in the to-do list management system
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    
    /**
     * Unique identifier for the task
     */
    private Long taskId;
    
    /**
     * Title/subject of the task
     */
    private String title;
    
    /**
     * Detailed description of the task
     */
    private String description;
    
    /**
     * Completion status of the task
     */
    private boolean completed;
    
    /**
     * Priority level: "LOW", "MEDIUM", or "HIGH"
     */
    private String priority;
    
    /**
     * Due date of the task in format YYYY-MM-DD
     */
    private String dueDate;
}
