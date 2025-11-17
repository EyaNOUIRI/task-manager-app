package com.taskManager.service;


import com.taskManager.model.Task;
import com.taskManager.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface TaskService {
    Page<Task> getTasks(User user, Pageable pageable);
    List<Task> getAllTasks(User user);
    Task getTaskById(Long id, User user);
    Task createTask(Task task, User user);
    Task updateTask(Long id, Task task, User user);
    void deleteTask(Long id, User user);
}