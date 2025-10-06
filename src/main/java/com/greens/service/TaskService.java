package com.greens.service;

import com.greens.model.Task;
import com.greens.model.User;
import com.greens.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

	private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) { this.taskRepository = taskRepository; }

    public Task create(Task task, User user) {
        task.setUser(user);
        return taskRepository.save(task);
    }

    public List<Task> getAll(User user) {
        return taskRepository.findByUser(user);
    }

    public Optional<Task> getById(Long id) { return taskRepository.findById(id); }

    public Task update(Task existing, Task updates) {
        if (updates.getTitle() != null) existing.setTitle(updates.getTitle());
        if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
        if (updates.getDueDate() != null) existing.setDueDate(updates.getDueDate());
        if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
        return taskRepository.save(existing);
    }

    public void delete(Task t) { taskRepository.delete(t); }
}
