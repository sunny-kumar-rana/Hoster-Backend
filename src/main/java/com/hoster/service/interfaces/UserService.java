package com.hoster.service.interfaces;

import com.hoster.dto.request.LoginRequest;
import com.hoster.dto.request.UserRequest;
import com.hoster.dto.response.LoginResponse;
import com.hoster.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createUser(UserRequest request);

    List<UserResponse> getAllUsers();

    LoginResponse login(LoginRequest request);

}
