package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.UserDTO;
import com.zidio_connections.zidio_connections.entity.User;
import com.zidio_connections.zidio_connections.enums.Role;
import com.zidio_connections.zidio_connections.repository.TokenBlacklistRepository;
import com.zidio_connections.zidio_connections.repository.UserRepository;
import com.zidio_connections.zidio_connections.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class AuthService {
    private final Set<String> blacklistedJti = new HashSet<>();

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    JwtUtil jwtUtil;
    @Autowired
    private TokenBlacklistRepository blacklistRepo;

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

        if (!user.getActive()) throw new RuntimeException("Account is deactivated");

        if (!passwordEncoder.matches(password, user.getPassword()))
            throw new RuntimeException("Invalid Credentials");
        return user;
    }

    public void logout(String token) {
        if (token != null && !token.isBlank()) {
            blacklistedJti.add(jwtUtil.getJti(token));
        }
        SecurityContextHolder.clearContext();
    }

    public boolean isTokenBlacklisted(String token) {
        return blacklistedJti.contains(jwtUtil.getJti(token));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void toggleUserActive(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setActive(!user.getActive());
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

    public User findByEmail(String email) {
        return userRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User findById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
    }

    public User getUserByUserName(String userName) {
        if (userName == null || userName.isBlank()) {
            throw new IllegalArgumentException("User name cannot be empty");
        }
        return userRepository.findByUserName(userName)
                .orElseThrow(() -> new RuntimeException("User not found with name: " + userName));
    }

}