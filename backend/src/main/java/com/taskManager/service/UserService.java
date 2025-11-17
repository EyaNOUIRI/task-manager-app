package com.taskManager.service;

import com.taskManager.model.User;
import org.springframework.security.core.userdetails.UserDetailsService;

/**
 * User service interface
 * Extends UserDetailsService for Spring Security
 */
public interface UserService extends UserDetailsService {
    User register(User user);                    // create new user
    User loadUserByUsername(String username);    // used by JWT filter
}