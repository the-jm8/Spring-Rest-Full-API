package com.task.controller;

import com.task.model.Task;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * TaskController - REST API endpoints for task management
 * Handles all HTTP requests related to task/to-do list management
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    // In-memory storage for tasks
    private List<Task> tasks = new ArrayList<>();
    private Long nextId = 6L;

    /**
     * Constructor - Initialize with sample tasks
     */
    public TaskController() {
        // Create 5 sample tasks with different priorities and statuses
        tasks.add(new Task(1L, "Complete Project Report", "Finish the quarterly project report and submit", false, "HIGH", "2026-02-15"));
        tasks.add(new Task(2L, "Review Code Changes", "Review pull requests from team members", false, "MEDIUM", "2026-02-12"));
        tasks.add(new Task(3L, "Update Documentation", "Update API documentation for v2.0", true, "MEDIUM", "2026-02-10"));
        tasks.add(new Task(4L, "Schedule Meeting", "Schedule sprint planning meeting with team", false, "LOW", "2026-02-13"));
        tasks.add(new Task(5L, "Bug Fixes", "Fix critical bugs reported by QA team", true, "HIGH", "2026-02-11"));
    }

    /**
     * GET /api/tasks
     * Retrieves all tasks
     * 
     * @return ResponseEntity with list of all tasks and HTTP 200 (OK)
     * 
     * Example Response:
     * [
     *   {
     *     "taskId": 1,
     *     "title": "Complete Project Report",
     *     "description": "Finish the quarterly project report",
     *     "completed": false,
     *     "priority": "HIGH",
     *     "dueDate": "2026-02-15"
     *   }
     * ]
     */
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(tasks);
    }

    /**
     * GET /api/tasks/{taskId}
     * Retrieves a specific task by its ID
     * 
     * @param taskId the task ID to search for
     * @return ResponseEntity with task if found (200 OK), or 404 NOT FOUND if not found
     * 
     * Example: GET /api/tasks/1
     */
    @GetMapping("/{taskId}")
    public ResponseEntity<?> getTaskById(@PathVariable Long taskId) {
        Optional<Task> task = tasks.stream()
                .filter(t -> t.getTaskId().equals(taskId))
                .findFirst();

        if (task.isPresent()) {
            return ResponseEntity.ok(task.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Task not found with id: " + taskId);
        }
    }

    /**
     * GET /api/tasks/status
     * Retrieves all tasks by completion status
     * 
     * @param completed true to get completed tasks, false for incomplete tasks
     * @return ResponseEntity with list of matching tasks and HTTP 200 (OK)
     * 
     * Example: GET /api/tasks/status?completed=false
     */
    @GetMapping("/status")
    public ResponseEntity<List<Task>> getTasksByStatus(@RequestParam boolean completed) {
        List<Task> result = tasks.stream()
                .filter(t -> t.isCompleted() == completed)
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    /**
     * GET /api/tasks/priority/{priority}
     * Retrieves all tasks with a specific priority level
     * 
     * @param priority the priority level (LOW, MEDIUM, HIGH)
     * @return ResponseEntity with list of matching tasks and HTTP 200 (OK)
     * 
     * Example: GET /api/tasks/priority/HIGH
     */
    @GetMapping("/priority/{priority}")
    public ResponseEntity<?> getTasksByPriority(@PathVariable String priority) {
        // Validate priority
        if (!priority.matches("(?i)LOW|MEDIUM|HIGH")) {
            return ResponseEntity.badRequest()
                    .body("Invalid priority. Must be: LOW, MEDIUM, or HIGH");
        }

        List<Task> result = tasks.stream()
                .filter(t -> t.getPriority().equalsIgnoreCase(priority))
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    /**
     * POST /api/tasks
     * Creates a new task
     * 
     * @param task the task object sent in request body
     * @return ResponseEntity with created task and HTTP 201 (CREATED)
     * 
     * Example Request:
     * {
     *   "title": "New Task",
     *   "description": "Task description",
     *   "completed": false,
     *   "priority": "MEDIUM",
     *   "dueDate": "2026-02-20"
     * }
     */
    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Task task) {
        // Validate required fields
        if (task.getTitle() == null || task.getTitle().trim().isEmpty() ||
            task.getPriority() == null || task.getPriority().trim().isEmpty() ||
            task.getDueDate() == null || task.getDueDate().trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Missing required fields: title, priority, dueDate");
        }

        // Validate priority
        if (!task.getPriority().matches("(?i)LOW|MEDIUM|HIGH")) {
            return ResponseEntity.badRequest()
                    .body("Invalid priority. Must be: LOW, MEDIUM, or HIGH");
        }

        // Validate date format (YYYY-MM-DD)
        if (!task.getDueDate().matches("\\d{4}-\\d{2}-\\d{2}")) {
            return ResponseEntity.badRequest()
                    .body("Invalid date format. Must be: YYYY-MM-DD");
        }

        // Assign auto-incremented ID
        task.setTaskId(nextId++);
        
        // Add task to collection
        tasks.add(task);
        
        // Return 201 CREATED
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }

    /**
     * PUT /api/tasks/{taskId}
     * Updates an existing task
     * 
     * @param taskId the task ID to update
     * @param updatedTask the updated task object
     * @return ResponseEntity with updated task and HTTP 200 (OK), or 404 NOT FOUND
     * 
     * Example Request:
     * {
     *   "title": "Updated Title",
     *   "description": "Updated description",
     *   "completed": false,
     *   "priority": "HIGH",
     *   "dueDate": "2026-02-20"
     * }
     */
    @PutMapping("/{taskId}")
    public ResponseEntity<?> updateTask(@PathVariable Long taskId, @RequestBody Task updatedTask) {
        Optional<Task> existingTask = tasks.stream()
                .filter(t -> t.getTaskId().equals(taskId))
                .findFirst();

        if (existingTask.isPresent()) {
            Task task = existingTask.get();
            
            // Update all fields
            if (updatedTask.getTitle() != null) task.setTitle(updatedTask.getTitle());
            if (updatedTask.getDescription() != null) task.setDescription(updatedTask.getDescription());
            task.setCompleted(updatedTask.isCompleted());
            if (updatedTask.getPriority() != null) task.setPriority(updatedTask.getPriority());
            if (updatedTask.getDueDate() != null) task.setDueDate(updatedTask.getDueDate());
            
            return ResponseEntity.ok(task);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Task not found with id: " + taskId);
        }
    }

    /**
     * PATCH /api/tasks/{taskId}/complete
     * Marks a task as completed
     * 
     * @param taskId the task ID to mark as completed
     * @return ResponseEntity with updated task and HTTP 200 (OK), or 404 NOT FOUND
     * 
     * Example: PATCH /api/tasks/1/complete
     */
    @PatchMapping("/{taskId}/complete")
    public ResponseEntity<?> completeTask(@PathVariable Long taskId) {
        Optional<Task> task = tasks.stream()
                .filter(t -> t.getTaskId().equals(taskId))
                .findFirst();

        if (task.isPresent()) {
            task.get().setCompleted(true);
            return ResponseEntity.ok(task.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Task not found with id: " + taskId);
        }
    }

    /**
     * DELETE /api/tasks/{taskId}
     * Deletes a task by ID
     * 
     * @param taskId the task ID to delete
     * @return ResponseEntity with 204 (NO CONTENT) if successful, 404 NOT FOUND if not found
     * 
     * Example: DELETE /api/tasks/1
     */
    @DeleteMapping("/{taskId}")
    public ResponseEntity<?> deleteTask(@PathVariable Long taskId) {
        Optional<Task> task = tasks.stream()
                .filter(t -> t.getTaskId().equals(taskId))
                .findFirst();

        if (task.isPresent()) {
            tasks.remove(task.get());
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Task not found with id: " + taskId);
        }
    }
}
