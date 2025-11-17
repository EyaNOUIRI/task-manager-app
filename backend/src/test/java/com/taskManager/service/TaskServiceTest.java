// src/test/java/com/taskManager/service/impl/TaskServiceImplTest.java

package com.taskManager.service;

import com.taskManager.model.Task;
import com.taskManager.model.User;
import com.taskManager.repository.TaskRepository;
import com.taskManager.service.EmailService;
import com.taskManager.service.impl.TaskServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    @Mock private TaskRepository taskRepository;
    @Mock private SimpMessagingTemplate messagingTemplate;
    @Mock private EmailService emailService;  // !

    @InjectMocks private TaskServiceImpl taskService;

    @Test
    void shouldCreateTaskAndSendWebSocketMessage() {
        User user = new User();
        user.setId(1L);

        Task task = new Task();
        task.setTitle("Test");
        task.setUser(user);

        when(taskRepository.save(any())).thenReturn(task);

        taskService.createTask(task, user);

        verify(taskRepository).save(task);
        verify(messagingTemplate).convertAndSend("/topic/tasks", "new");
    }

    @Test
    void shouldSendDailyEmailReminders() {
        User user = new User();
        user.setId(1L);
        user.setUsername("eya");
        user.setEmail("eya@gmail.com");

        Task dueTask = new Task();
        dueTask.setTitle("Rappel");
        dueTask.setDueDate(LocalDate.now());
        dueTask.setUser(user);

        when(taskRepository.findByDueDateAndCompletedFalse(LocalDate.now()))
                .thenReturn(List.of(dueTask));

        taskService.sendDueTaskReminders();

        verify(emailService).sendEmail(
                eq("eya@gmail.com"),
                eq("Task Due Today: Rappel"),
                anyString()
        );
    }
}