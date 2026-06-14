package com.hoster.service.impl;

import com.hoster.dto.request.LoginRequest;
import com.hoster.dto.request.UserRequest;
import com.hoster.dto.response.LoginResponse;
import com.hoster.dto.response.UserResponse;
import com.hoster.entity.User;
import com.hoster.exception.DuplicateResourceException;
import com.hoster.exception.ResourceNotFoundException;
import com.hoster.mapper.UserMapper;
import com.hoster.repository.UserRepository;
import com.hoster.security.JwtService;
import com.hoster.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public UserResponse createUser(UserRequest request){

        if (userRepository.existsByEmail(request.getEmail())){
            throw new DuplicateResourceException("Email already exists");
        }
        if (userRepository.existsByPhone(request.getPhone())){
            throw new DuplicateResourceException("Phone already exists");
        }

        User user = userMapper.toEntity(request);
        user.setPasswordHash(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        User savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser);
    }

    @Override
    public List<UserResponse> getAllUsers(){
        List<User> usersList = userRepository.findAll();
        return userMapper.toResponseList(usersList);
    }

    @Override
    public LoginResponse login (LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new ResourceNotFoundException("Invalid credentials"));

        String token = jwtService.generateToken(request.getEmail());

        boolean passwordMatches = passwordEncoder.matches(request.getPassword(), user.getPasswordHash());

        if(!passwordMatches){
            throw new ResourceNotFoundException("Invalid credentials");
        }

        return new LoginResponse(token, user.getEmail(), user.getRole());
    }
}
