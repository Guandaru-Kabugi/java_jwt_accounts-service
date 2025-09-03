package com.learning2.accounts_jwt.dtos;

import com.learning2.accounts_jwt.model.Role;
import lombok.Data;

@Data
public class CustomUserRequest {
    private String email;
    private Role role;
    private String username;
    private String password;
}
