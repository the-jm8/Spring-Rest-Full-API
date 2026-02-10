package com.student.controller;

import com.student.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * StudentController - REST API endpoints for student management
 * Handles all HTTP requests related to student registration and information
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    // In-memory storage for students (instead of database)
    // In a real application, this would be replaced with a database and repository
    private List<Student> students = new ArrayList<>();
    private Long nextStudentId = 6L;

    /**
     * Constructor - Initialize with sample students (5 different students)
     */
    public StudentController() {
        // Create 5 sample students with different majors and GPAs
        students.add(new Student(1L, "John", "Smith", "john.smith@university.edu", "Computer Science", 3.85));
        students.add(new Student(2L, "Sarah", "Johnson", "sarah.johnson@university.edu", "Business Administration", 3.92));
        students.add(new Student(3L, "Michael", "Brown", "michael.brown@university.edu", "Computer Science", 3.45));
        students.add(new Student(4L, "Emily", "Davis", "emily.davis@university.edu", "Engineering", 3.78));
        students.add(new Student(5L, "David", "Wilson", "david.wilson@university.edu", "Business Administration", 3.65));
    }

    /**
     * GET /api/students
     * Retrieves all students from the system
     * 
     * @return ResponseEntity with list of all students and HTTP 200 (OK)
     * 
     * Example Response (200):
     * [
     *   {
     *     "studentId": 1,
     *     "firstName": "John",
     *     "lastName": "Smith",
     *     "email": "john.smith@university.edu",
     *     "major": "Computer Science",
     *     "gpa": 3.85
     *   }
     * ]
     */
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        // Returns 200 OK with list of all students
        return ResponseEntity.ok(students);
    }

    /**
     * GET /api/students/{studentId}
     * Retrieves a specific student by their ID
     * 
     * @param studentId the student ID to search for
     * @return ResponseEntity with student if found (200 OK), or 404 NOT FOUND if not found
     * 
     * Example Success Response (200):
     * {
     *   "studentId": 1,
     *   "firstName": "John",
     *   "lastName": "Smith",
     *   "email": "john.smith@university.edu",
     *   "major": "Computer Science",
     *   "gpa": 3.85
     * }
     * 
     * Example Error Response (404):
     * {
     *   "message": "Student not found with ID: 999"
     * }
     */
    @GetMapping("/{studentId}")
    public ResponseEntity<?> getStudentById(@PathVariable Long studentId) {
        // Search for student with given ID
        Optional<Student> student = students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst();

        // Return 200 OK if found, 404 NOT FOUND if not found
        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Student not found with ID: " + studentId);
        }
    }

    /**
     * GET /api/students/major/{major}
     * Retrieves all students with a specific major
     * 
     * @param major the major to filter by (e.g., "Computer Science")
     * @return ResponseEntity with list of students with matching major and HTTP 200 (OK)
     * 
     * Example Request: GET /api/students/major/Computer Science
     * Example Response (200):
     * [
     *   {
     *     "studentId": 1,
     *     "firstName": "John",
     *     "lastName": "Smith",
     *     "email": "john.smith@university.edu",
     *     "major": "Computer Science",
     *     "gpa": 3.85
     *   },
     *   {
     *     "studentId": 3,
     *     "firstName": "Michael",
     *     "lastName": "Brown",
     *     "email": "michael.brown@university.edu",
     *     "major": "Computer Science",
     *     "gpa": 3.45
     *   }
     * ]
     */
    @GetMapping("/major/{major}")
    public ResponseEntity<List<Student>> getStudentsByMajor(@PathVariable String major) {
        // Filter students by major
        List<Student> result = students.stream()
                .filter(s -> s.getMajor().equalsIgnoreCase(major))
                .toList();

        // Return 200 OK with matching students
        return ResponseEntity.ok(result);
    }

    /**
     * GET /api/students/filter?gpa={minGpa}
     * Filters students with GPA greater than or equal to the minimum value
     * 
     * @param minGpa the minimum GPA threshold (e.g., 3.5)
     * @return ResponseEntity with list of filtered students and HTTP 200 (OK)
     * 
     * Example Request: GET /api/students/filter?gpa=3.7
     * Example Response (200):
     * [
     *   {
     *     "studentId": 1,
     *     "firstName": "John",
     *     "lastName": "Smith",
     *     "email": "john.smith@university.edu",
     *     "major": "Computer Science",
     *     "gpa": 3.85
     *   },
     *   {
     *     "studentId": 2,
     *     "firstName": "Sarah",
     *     "lastName": "Johnson",
     *     "email": "sarah.johnson@university.edu",
     *     "major": "Business Administration",
     *     "gpa": 3.92
     *   }
     * ]
     */
    @GetMapping("/filter")
    public ResponseEntity<List<Student>> filterStudentsByGpa(@RequestParam Double gpa) {
        // Filter students by minimum GPA
        List<Student> result = students.stream()
                .filter(s -> s.getGpa() >= gpa)
                .toList();

        // Return 200 OK with filtered students
        return ResponseEntity.ok(result);
    }

    /**
     * POST /api/students
     * Registers a new student in the system
     * 
     * @param student the student object sent in request body
     * @return ResponseEntity with created student and HTTP 201 (CREATED)
     * 
     * Example Request:
     * {
     *   "firstName": "Lisa",
     *   "lastName": "Anderson",
     *   "email": "lisa.anderson@university.edu",
     *   "major": "Engineering",
     *   "gpa": 3.88
     * }
     * 
     * Example Response (201):
     * {
     *   "studentId": 6,
     *   "firstName": "Lisa",
     *   "lastName": "Anderson",
     *   "email": "lisa.anderson@university.edu",
     *   "major": "Engineering",
     *   "gpa": 3.88
     * }
     */
    @PostMapping
    public ResponseEntity<Student> registerStudent(@RequestBody Student student) {
        // Assign auto-incremented ID
        student.setStudentId(nextStudentId++);
        
        // Add student to collection
        students.add(student);
        
        // Return 201 CREATED with the newly registered student
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    /**
     * PUT /api/students/{studentId}
     * Updates student information
     * 
     * @param studentId the student ID to update
     * @param updatedStudent the updated student data
     * @return ResponseEntity with updated student (200 OK) if successful, or 404 NOT FOUND if not found
     * 
     * Example Request:
     * {
     *   "firstName": "John",
     *   "lastName": "Doe",
     *   "email": "john.doe@university.edu",
     *   "major": "Data Science",
     *   "gpa": 3.90
     * }
     * 
     * Example Success Response (200):
     * {
     *   "studentId": 1,
     *   "firstName": "John",
     *   "lastName": "Doe",
     *   "email": "john.doe@university.edu",
     *   "major": "Data Science",
     *   "gpa": 3.90
     * }
     * 
     * Example Error Response (404):
     * {
     *   "message": "Student not found with ID: 999"
     * }
     */
    @PutMapping("/{studentId}")
    public ResponseEntity<?> updateStudent(@PathVariable Long studentId, @RequestBody Student updatedStudent) {
        // Find student by ID
        Optional<Student> existingStudent = students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst();

        if (existingStudent.isPresent()) {
            // Get the existing student
            Student student = existingStudent.get();
            
            // Update all fields
            student.setFirstName(updatedStudent.getFirstName());
            student.setLastName(updatedStudent.getLastName());
            student.setEmail(updatedStudent.getEmail());
            student.setMajor(updatedStudent.getMajor());
            student.setGpa(updatedStudent.getGpa());
            
            // Return 200 OK with updated student
            return ResponseEntity.ok(student);
        } else {
            // Return 404 NOT FOUND if student doesn't exist
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Student not found with ID: " + studentId);
        }
    }
}
