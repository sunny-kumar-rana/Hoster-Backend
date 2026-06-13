package com.hoster.controller;

import com.hoster.dto.request.LoginRequest;
import com.hoster.dto.request.UserRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.LoginResponse;
import com.hoster.dto.response.UserResponse;
import com.hoster.service.interfaces.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request){

        LoginResponse response = userService.login(request);

        return new ApiResponse<>(
                true,
                "Login Successful",
                response,
                LocalDateTime.now()
        );
    }

    @PostMapping("/register")
    public ApiResponse<UserResponse> createUser(@Valid @RequestBody UserRequest request){
        UserResponse response = userService.createUser(request);

        return new ApiResponse<>(
                true,
                "User created successfully",
                response,
                LocalDateTime.now()
        );
    }
}
