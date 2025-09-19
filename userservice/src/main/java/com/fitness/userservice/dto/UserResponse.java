package com.fitness.userservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponse {
    public String id;
    public String email;
    public String password;
    public String firstname;
    public String lastname;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
