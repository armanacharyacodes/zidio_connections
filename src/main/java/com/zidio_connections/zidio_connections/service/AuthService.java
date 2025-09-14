package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.UserDTO;
import com.zidio_connections.zidio_connections.entity.User;
import com.zidio_connections.zidio_connections.enums.Role;
import com.zidio_connections.zidio_connections.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class AuthService {
    private final Set<String> blacklistedTokens = new HashSet<>();

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User register(UserDTO userDTO) {
        if (userRepository.findByUserEmail(userDTO.getUserEmail()).isPresent()) {
            throw new RuntimeException("User already exists with this email");
        }

        User user = new User();
        user.setUserName(userDTO.getUserName());
        user.setUserEmail(userDTO.getUserEmail());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setRole(userDTO.getRole());
        return userRepository.save(user);
    }

    public User login(String email, String password) {
        User user = userRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid Credentials"));

        if (!user.isActive()) throw new RuntimeException("Account is deactivated");

        if (!passwordEncoder.matches(password, user.getPassword()))
            throw new RuntimeException("Invalid Credentials");
        return user;
    }

    public void logoutSimple() {
        SecurityContextHolder.clearContext();
    }

    public boolean isTokenBlacklisted(String token) {
        return blacklistedTokens.contains(token);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void toggleUserActive(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setActive(!user.isActive());
        userRepository.save(user);
    }

    public List<User> getAllAdmins() {
        return userRepository.findByRole(Role.ROLE_ADMIN);
    }

    public void deleteAdmin(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        if (user.getRole() != Role.ROLE_ADMIN) {
            throw new RuntimeException("User is not an ADMIN");
        }
        userRepository.delete(user);
    }
}