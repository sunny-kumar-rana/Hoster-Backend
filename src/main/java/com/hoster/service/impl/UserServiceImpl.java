package com.hoster.service.impl;

import com.hoster.dto.response.UserResponse;
import com.hoster.entity.User;
import com.hoster.mapper.UserMapper;
import com.hoster.repository.UserRepository;
import com.hoster.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserResponse> getAllUsers(){
        List<User> usersList = userRepository.findAll();
        return userMapper.toResponseList(usersList);
    }

}
