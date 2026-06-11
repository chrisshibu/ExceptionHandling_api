package com.example.simpleCrud.service;

import com.example.simpleCrud.dto.UserDto.UserRequest;
import com.example.simpleCrud.dto.UserDto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserRequest request);
    UserResponse getUserById(Long id);
    List<UserResponse> getAllUsers();
    void deleteUser(Long id);

}
