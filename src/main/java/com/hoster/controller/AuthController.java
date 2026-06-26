package com.hoster.controller;

import com.hoster.dto.request.LoginRequest;
import com.hoster.dto.request.UserRequest;
import com.hoster.dto.response.ApiResponse;
import com.hoster.dto.response.LoginResponse;
import com.hoster.dto.response.UserResponse;
import com.hoster.service.interfaces.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Auth Controller", description = "Operations Related to Authentications")
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Login", description = "Log's in a User")
    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request){

        LoginResponse response = authService.login(request);

        return new ApiResponse<>(
                true,
                "Login Successful",
                response,
                LocalDateTime.now()
        );
    }

    @Operation(summary = "Create User", description = "Creates a new User in the System")
    @PostMapping("/register")
    public ApiResponse<UserResponse> createUser(@Valid @RequestBody UserRequest request){
        UserResponse response = authService.register(request);

        return new ApiResponse<>(
                true,
                "User created successfully",
                response,
                LocalDateTime.now()
        );
    }
}
