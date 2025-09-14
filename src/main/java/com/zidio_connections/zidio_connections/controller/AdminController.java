package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.entity.User;
import com.zidio_connections.zidio_connections.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AuthService authService;

    @GetMapping("/users")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(authService.getAllUsers());
    }

    @PutMapping("/toggle/{userId}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> toggleUserStatus(@PathVariable Long userId) {
        authService.toggleUserActive(userId);
        return ResponseEntity.ok("User status toggled");
    }

    @GetMapping("/admins")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<User>> getAllAdmins() {
        return ResponseEntity.ok(authService.getAllAdmins());
    }

    @DeleteMapping("/deleteAdmin/{userId}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> deleteAdmin(@PathVariable Long userId) {
        authService.deleteAdmin(userId);
        return ResponseEntity.ok("Admin deleted");
    }

    @GetMapping("/adminCheck")
    public String adminCheck() {
        return "Admin Controller";
    }
}