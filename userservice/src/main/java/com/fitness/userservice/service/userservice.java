package com.fitness.userservice.service;


import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fitness.userservice.repository.UserReporistory;

@Service
public class userservice {

    @Autowired
    private UserReporistory reporistory;

    public UserResponse getUserProfile(String userId) {

        User user = reporistory.findById(userId).orElseThrow(() -> new RuntimeException("user not found"));

        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setEmail(user.getEmail());
        userResponse.setFirstname(user.getFirstname());
        userResponse.setLastname(user.getLastname());
        userResponse.setPassword(user.getPassword());
        userResponse.setCreatedAt(user.getCreatedAt());
        userResponse.setUpdatedAt(user.getUpdatedAt());

        return userResponse;
    }

    public UserResponse register(RegisterRequest Request) {

        if (reporistory.existsByEmail(Request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setEmail(Request.getEmail());
        user.setPassword(Request.getPassword());
        user.setFirstname(Request.getFirstname());
        user.setLastname(Request.getLastname());

        User saveduser = reporistory.save(user);
        UserResponse userResponse = new UserResponse();
        userResponse.setId(saveduser.getId());
        userResponse.setEmail(saveduser.getEmail());
        userResponse.setFirstname(saveduser.getFirstname());
        userResponse.setLastname(saveduser.getLastname());
        userResponse.setPassword(saveduser.getPassword());
        userResponse.setCreatedAt(saveduser.getCreatedAt());
        userResponse.setUpdatedAt(saveduser.getUpdatedAt());
        return userResponse;
    }

    public Boolean existByUserId(String userId) {
        return reporistory.existsById(userId);
    }
}
