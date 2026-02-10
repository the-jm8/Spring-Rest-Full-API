package com.student.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Student Entity/Model Class
 * Represents a student in the registration system with academic information
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    
    /**
     * Unique identifier for the student
     */
    private Long studentId;
    
    /**
     * First name of the student
     */
    private String firstName;
    
    /**
     * Last name of the student
     */
    private String lastName;
    
    /**
     * Email address of the student
     */
    private String email;
    
    /**
     * Major/Field of study
     */
    private String major;
    
    /**
     * Grade Point Average (0.0 to 4.0)
     */
    private Double gpa;
}
