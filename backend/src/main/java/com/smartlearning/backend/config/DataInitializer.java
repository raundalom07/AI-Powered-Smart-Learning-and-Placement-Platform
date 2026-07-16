package com.smartlearning.backend.config;

import com.smartlearning.backend.entity.Role;
import com.smartlearning.backend.entity.User;
import com.smartlearning.backend.repository.RoleRepository;
import com.smartlearning.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        createUser(
                "System",
                "Admin",
                "admin@smartlearning.com",
                "admin123",
                "9999999999",
                "ADMIN"
        );

        createUser(
                "Om",
                "Raundal",
                "om@student.com",
                "student123",
                "8888888888",
                "STUDENT"
        );

        createUser(
                "Rahul",
                "Sharma",
                "rahul@techsolutions.com",
                "recruiter123",
                "7777777777",
                "RECRUITER"
        );

    }

    private void createUser(
            String firstName,
            String lastName,
            String email,
            String password,
            String phone,
            String roleName) {

        if (userRepository.findByEmail(email).isPresent()) {
            return;
        }

        Role role = roleRepository.findByRoleName(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        User user = new User();

        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setPhone(phone);
        user.setRole(role);

        userRepository.save(user);
    }

    
}