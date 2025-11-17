package com.taskManager.dto;

import lombok.Data;

/**
 * DTO for user registration
 * We don't expose password in responses
 */
@Data
public class UserDTO {
    private String username;
    private String password;
    private String email;
}