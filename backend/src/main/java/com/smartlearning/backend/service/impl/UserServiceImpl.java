package com.smartlearning.backend.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.smartlearning.backend.dto.AuthResponse;
import com.smartlearning.backend.dto.LoginRequest;
import com.smartlearning.backend.entity.Role;
import com.smartlearning.backend.entity.User;
import com.smartlearning.backend.exception.UnauthorizedException;
import com.smartlearning.backend.repository.RoleRepository;
import com.smartlearning.backend.repository.UserRepository;
import com.smartlearning.backend.service.UserService;
import com.smartlearning.backend.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    
    @Override
    public User saveUser(User user) {

        Role studentRole = roleRepository
                .findByRoleName("STUDENT")
                .orElseThrow(() -> new RuntimeException("Student role not found"));

        user.setRole(studentRole);
        user.setIsActive(true);

        // Encrypt Password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public User updateUser(Long id, User user) {
        user.setId(id);
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new UnauthorizedException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user.getEmail());

        return new AuthResponse(token, "Bearer");
    }
}