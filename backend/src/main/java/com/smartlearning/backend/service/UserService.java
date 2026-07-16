package com.smartlearning.backend.service;

import java.util.List;
import java.util.Optional;

import com.smartlearning.backend.dto.AuthResponse;
import com.smartlearning.backend.dto.LoginRequest;
import com.smartlearning.backend.entity.User;

public interface UserService {

    User saveUser(User user);

    List<User> getAllUsers();

    Optional<User> getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);

    AuthResponse login(LoginRequest request);
}