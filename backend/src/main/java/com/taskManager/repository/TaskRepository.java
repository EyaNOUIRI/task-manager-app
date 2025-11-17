package com.taskManager.repository;

import com.taskManager.model.Task;
import com.taskManager.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    Page<Task> findByUser(User user, Pageable pageable);
    List<Task> findByUser(User user);
    List<Task> findByDueDateAndCompletedFalse(LocalDate dueDate);
}