package org.example.tasktimetracker.controller;

import jakarta.validation.Valid;
import org.example.tasktimetracker.entity.Task;
import org.example.tasktimetracker.entity.TimeRecord;
import org.example.tasktimetracker.dto.CreateTaskRequest;
import org.example.tasktimetracker.dto.UpdateTaskStatusRequest;
import org.example.tasktimetracker.repository.TaskRepository;
import org.example.tasktimetracker.repository.TimeRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Set;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private static final Set<String> ALLOWED_STATUSES = Set.of("NEW", "IN_PROGRESS", "DONE");

    @Autowired
    private TaskRepository taskRepository; // Task repository
    @Autowired
    private TimeRecordRepository timeRecordRepository; // Time record repository

    // Get methods
    /**
     * Get all tasks
     * @return
     */
    @GetMapping(produces = "application/json")
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    /**
     * Get task info by id
     * @param id
     * @return
     */
    @GetMapping(value ="/{id}", produces = "application/json")
    public ResponseEntity<Task> getTask(@PathVariable long id) {
        Task task = taskRepository.findById(id).orElse(null);
        if (task == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(task);
        }
    }

    // Post methods
    /**
     * Create new task
     * @param taskRequest
     * @return
     */
    @PostMapping(value = "/create", consumes = "application/json", produces = "application/json")
    public ResponseEntity<Task> createTask(@Valid @RequestBody CreateTaskRequest taskRequest) {
        Task task = new Task();
        task.setTitle(taskRequest.getTitle().trim());
        task.setDescription(taskRequest.getDescription());
        String status = taskRequest.getStatus().trim();
        validateStatus(status);
        task.setStatus(status);

        Task createdTask = taskRepository.save(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    /**
     * Update task status by id
     * @param id
     * @param payload
     * @return
     */
    @PatchMapping(value = "/{id}/status", consumes = "application/json", produces = "application/json")
    public ResponseEntity<Task> updateTaskStatus(@PathVariable long id, @Valid @RequestBody UpdateTaskStatusRequest payload) {
        Task task = taskRepository.findById(id).orElse(null);
        if (task == null) {
            return ResponseEntity.notFound().build();
        }

        String normalizedStatus = payload.getStatus().trim();
        validateStatus(normalizedStatus);

        task.setStatus(normalizedStatus);
        Task updatedTask = taskRepository.save(task);
        return ResponseEntity.ok(updatedTask);
    }

    // Delete methods
    /**
     * Delete task
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Task> deleteTask(@PathVariable long id) {
        List<TimeRecord> timeRecords = timeRecordRepository.findByTaskId(id);
        Task task = taskRepository.findById(id).orElse(null);
        if (task == null) {
            return ResponseEntity.notFound().build();
        } else {
            timeRecordRepository.deleteAll(timeRecords);
            taskRepository.delete(task);
            return ResponseEntity.noContent().build();
        }
    }

    // Validation status
    private void validateStatus(String status) {
        if (!ALLOWED_STATUSES.contains(status)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Field 'status' must be one of: NEW, IN_PROGRESS, DONE"
            );
        }
    }
}
