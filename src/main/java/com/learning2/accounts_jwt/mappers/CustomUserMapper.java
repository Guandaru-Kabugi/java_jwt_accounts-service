package com.learning2.accounts_jwt.mappers;

import com.learning2.accounts_jwt.dtos.CustomUserRequest;
import com.learning2.accounts_jwt.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class CustomUserMapper {
    private final PasswordEncoder passwordEncoder;

    public CustomUserMapper(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }


    public void mapToCustomUser(CustomUserRequest customUserRequest, User customUser){
        customUser.setEmail(customUserRequest.getEmail());
        customUser.setRole(customUserRequest.getRole());
        customUser.setUsername(customUserRequest.getUsername());
        customUser.setPassword(passwordEncoder.encode(customUserRequest.getPassword()));
    }


}
