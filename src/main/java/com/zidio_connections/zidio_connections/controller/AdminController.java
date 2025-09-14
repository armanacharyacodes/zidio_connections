package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.AdminActionDTO;
import com.zidio_connections.zidio_connections.entity.User;
import com.zidio_connections.zidio_connections.service.AdminModuleService;
import com.zidio_connections.zidio_connections.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AuthService authService;
    private final AdminModuleService adminModuleService;

    @GetMapping("/users")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = authService.getAllUsers();
        if (users.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/admins")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<User>> getAllAdmins() {
        List<User> admins = authService.getAllAdmins();
        if (admins.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(admins);
    }

    @PutMapping("/toggle/{userId}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<?> toggleUserStatus(@PathVariable Long userId) {
        try {
            AdminActionDTO dto = adminModuleService.toggleUserStatus(userId);
            return ResponseEntity.ok(dto);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @GetMapping("/audit/myActions")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<AdminActionDTO>> getMyActionLogs() {
        // Get currently logged-in admin email directly
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User me = authService.findByEmail(email);

        List<AdminActionDTO> logs = adminModuleService.getLogsByAdmin(me.getId());
        if (logs.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/logs/admin/{adminId}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<AdminActionDTO>> getLogsByAdmin(@PathVariable Long adminId) {
        List<AdminActionDTO> logs = adminModuleService.getLogsByAdmin(adminId);
        if (logs.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/logs/user/{userId}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<?> getLogsByUser(@PathVariable Long userId) {
        try {
            List<AdminActionDTO> logs = adminModuleService.getLogsByUser(userId);
            if (logs.isEmpty()) return ResponseEntity.noContent().build();
            return ResponseEntity.ok(logs);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @DeleteMapping("/deleteAdmin/{userId}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<?> deleteAdmin(@PathVariable Long userId) {
        try {
            adminModuleService.deleteAdmin(userId);
            return ResponseEntity.ok("Admin deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}