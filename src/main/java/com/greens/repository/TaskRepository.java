package com.greens.repository;

import com.greens.model.Task;
import com.greens.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public class TaskRepository {
    List<Task> findByUser(User user);

}

