package com.taskManager.service.impl;

import com.taskManager.model.Task;
import com.taskManager.model.User;
import com.taskManager.repository.TaskRepository;
import com.taskManager.service.EmailService;
import com.taskManager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired private TaskRepository taskRepo;
    @Autowired private SimpMessagingTemplate messagingTemplate;
    @Autowired private EmailService emailService;

    @Override
    public Page<Task> getTasks(User user, Pageable pageable) {
        return taskRepo.findByUser(user, pageable);
    }

    @Override
    public List<Task> getAllTasks(User user) {
        return taskRepo.findByUser(user);
    }

    @Override
    public Task getTaskById(Long id, User user) {
        Task task = taskRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
        if (!task.getUser().getId().equals(user.getId()))
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your task");
        return task;
    }

    @Override
    public Task createTask(Task task, User user) {
        task.setUser(user);
        Task saved = taskRepo.save(task);
        messagingTemplate.convertAndSend("/topic/tasks", "new");
        return saved;
    }

    @Override
    public Task updateTask(Long id, Task taskDetails, User user) {
        Task task = getTaskById(id, user);
        task.setTitle(taskDetails.getTitle());
        task.setDescription(taskDetails.getDescription());
        task.setCompleted(taskDetails.isCompleted());
        task.setPriority(taskDetails.getPriority());
        task.setDueDate(taskDetails.getDueDate());
        Task updated = taskRepo.save(task);
        messagingTemplate.convertAndSend("/topic/tasks", "updated");
        return updated;
    }

    @Override
    public void deleteTask(Long id, User user) {
        Task task = getTaskById(id, user);
        taskRepo.delete(task);
        messagingTemplate.convertAndSend("/topic/tasks", "deleted:" + id);
    }

    // Daily at 9:00 AM
    @Scheduled(cron = "0 0 9 * * ?")
    public void sendDueTaskReminders() {
        LocalDate today = LocalDate.now();
        List<Task> dueTasks = taskRepo.findByDueDateAndCompletedFalse(today);
        dueTasks.forEach(task -> {
            User u = task.getUser();
            if (u.getEmail() != null && !u.getEmail().isBlank()) {
                emailService.sendEmail(u.getEmail(),
                        "Task Due Today: " + task.getTitle(),
                        "Hi " + u.getUsername() + ",\n\nYour task \"" + task.getTitle() + "\" is due today!\n\nGood luck!");
            }
        });
    }
}