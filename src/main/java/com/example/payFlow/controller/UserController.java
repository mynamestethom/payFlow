package com.example.payFlow.controller;

import com.example.payFlow.dto.CreateUserRequest;
import com.example.payFlow.dto.UserResponse;
import com.example.payFlow.model.User;
import com.example.payFlow.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    public UserResponse createUser(@Valid @RequestBody CreateUserRequest request){
        User user = userService.createUser(request);
        return userService.toResponse(user);
    }
}
