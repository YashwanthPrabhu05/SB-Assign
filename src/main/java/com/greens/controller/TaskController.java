package com.greens.controller;

import com.greens.model.Task;
import com.greens.model.User;
import com.greens.service.TaskService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

	 private final TaskService taskService;
	    public TaskController(TaskService taskService) { this.taskService = taskService; }

	    private User getCurrentUser(Authentication auth) {
	        return (User) auth.getPrincipal(); // set in JwtAuthenticationFilter
	    }

	    @PostMapping
	    public ResponseEntity<Task> create(@RequestBody Task task, Authentication auth) {
	        User user = getCurrentUser(auth);
	        return ResponseEntity.ok(taskService.create(task, user));
	    }

	    @GetMapping
	    public ResponseEntity<List<Task>> all(Authentication auth) {
	        User user = getCurrentUser(auth);
	        return ResponseEntity.ok(taskService.getAll(user));
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Task updates, Authentication auth) {
	        User user = getCurrentUser(auth);
	        return taskService.getById(id)
	                .map(existing -> {
	                    if (!existing.getUser().getId().equals(user.getId())) return ResponseEntity.status(403).build();
	                    return ResponseEntity.ok(taskService.update(existing, updates));
	                }).orElse(ResponseEntity.notFound().build());
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<?> delete(@PathVariable Long id, Authentication auth) {
	        User user = getCurrentUser(auth);
	        return taskService.getById(id)
	                .map(existing -> {
	                    if (!existing.getUser().getId().equals(user.getId())) return ResponseEntity.status(403).build();
	                    taskService.delete(existing);
	                    return ResponseEntity.ok().build();
	                }).orElse(ResponseEntity.notFound().build());
	    }
}
