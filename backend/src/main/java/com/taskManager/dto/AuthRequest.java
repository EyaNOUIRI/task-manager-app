// AuthRequest.java
package com.taskManager.dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}
