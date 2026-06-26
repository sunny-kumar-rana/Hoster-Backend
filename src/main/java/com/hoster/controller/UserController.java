package com.hoster.controller;

import com.hoster.dto.response.UserResponse;
import com.hoster.service.interfaces.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "User Controller", description = "Operations related to Users")
public class UserController {

    private final UserService userService;

    @Operation(summary = "Get all Users", description = "fetches all the Users in the System")
    @GetMapping
    public List<UserResponse> getAllUsers(){
        return userService.getAllUsers();
    }

    @Operation(summary = "Me", description = "fetches the current logged in User")
    @GetMapping("/me")
    public String me(Authentication authentication){
        return authentication.getName();
    }

}
