// src/test/java/com/taskManager/controller/TaskControllerTest.java

package com.taskManager.controller;

import com.taskManager.model.User;
import com.taskManager.service.UserService;
import com.taskManager.config.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional  // ← Nettoie la base après chaque test
class TaskControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private UserService userService;

    private String token;

    @BeforeEach
    void setUp() {
        // Créer un utilisateur unique à chaque test
        User user = new User();
        user.setUsername("testuser_" + System.currentTimeMillis());
        user.setPassword("123456");
        user.setEmail("test" + System.currentTimeMillis() + "@test.com");
        userService.register(user);

        token = jwtUtil.generateToken(user);
    }

    @Test
    void shouldCreateAndRetrieveTask() throws Exception {
        mockMvc.perform(post("/api/tasks")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                    {
                        "title": "Tâche de test",
                        "priority": "HIGH"
                    }
                    """))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/tasks")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$..title").value(org.hamcrest.Matchers.hasItem("Tâche de test")));
    }

    @Test
    void shouldExportCsv() throws Exception {
        mockMvc.perform(get("/api/tasks/export/csv")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(content().contentType("text/csv"));
    }
}