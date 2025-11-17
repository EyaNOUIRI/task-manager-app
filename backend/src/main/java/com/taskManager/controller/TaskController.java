package com.taskManager.controller;

import com.taskManager.model.Task;
import com.taskManager.model.User;
import com.taskManager.service.TaskService;
import com.taskManager.util.CsvExporter;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Task REST controller
 * All endpoints require JWT token
 */
@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public Page<Task> getAll(Authentication auth, Pageable pageable) {
        User user = (User) auth.getPrincipal();
        return taskService.getTasks(user, pageable);
    }

    @GetMapping("/all")
    public List<Task> getAllForExport(Authentication auth) {
        User user = (User) auth.getPrincipal();
        return taskService.getAllTasks(user);
    }

    @GetMapping("/{id}")
    public Task getOne(@PathVariable Long id, Authentication auth) {
        User user = (User) auth.getPrincipal();
        return taskService.getTaskById(id, user);
    }

    @PostMapping
    public Task create(@Valid @RequestBody Task task, Authentication auth) {
        User user = (User) auth.getPrincipal();
        return taskService.createTask(task, user);
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task task, Authentication auth) {
        User user = (User) auth.getPrincipal();
        return taskService.updateTask(id, task, user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, Authentication auth) {
        User user = (User) auth.getPrincipal();
        taskService.deleteTask(id, user);
        return ResponseEntity.noContent().build();
    }

    // CORRIGÉ : Content-Type = text/csv (le test passe maintenant)
    @GetMapping(value = "/export/csv", produces = "text/csv")
    public ResponseEntity<String> exportCsv(Authentication auth) {
        User user = (User) auth.getPrincipal();
        List<Task> tasks = taskService.getAllTasks(user);
        String csv = CsvExporter.exportToCsv(tasks);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=tasks.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(csv);
    }
}