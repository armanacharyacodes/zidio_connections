package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.AdminActionDTO;
import com.zidio_connections.zidio_connections.entity.Admin;
import com.zidio_connections.zidio_connections.entity.User;
import com.zidio_connections.zidio_connections.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminModuleService {

    private final AdminRepository adminRepository;
    private final AuthService authService;

    @Transactional
    public Admin logAction(Long targetUserId, String action) {
        User adminUser = getCurrentAdmin();

        Admin log = new Admin();
        log.setAdminId(adminUser.getId());
        log.setTargetUserId(targetUserId);
        log.setAction(action);
        log.setTimeStamp(LocalDateTime.now());
        log.setUser(adminUser);

        return adminRepository.save(log);
    }

    public AdminActionDTO toggleUserStatus(Long targetUserId) {
        User targetUser = getExistingUser(targetUserId);

        authService.toggleUserActive(targetUserId);
        Admin log = logAction(targetUserId, "TOGGLE_ACTIVE");

        return toDTO(log);
    }

    public void deleteAdmin(Long targetUserId) {
        getExistingUser(targetUserId);

        logAction(targetUserId, "DELETE_ADMIN");
        authService.deleteAdmin(targetUserId);
    }

    public List<AdminActionDTO> getLogsByAdmin(Long adminId) {
        return adminRepository.findByAdminId(adminId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public List<AdminActionDTO> getLogsByUser(Long targetUserId) {
        getExistingUser(targetUserId);

        return adminRepository.findByTargetUserId(targetUserId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private AdminActionDTO toDTO(Admin log) {
        return AdminActionDTO.builder()
                .userId(log.getAdminId())
                .targetUserId(log.getTargetUserId())
                .action(log.getAction())
                .build();
    }

    private User getCurrentAdmin() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return authService.findByEmail(email);
    }

    private User getExistingUser(Long userId) {
        try {
            return authService.findById(userId);
        } catch (RuntimeException e) {
            throw new RuntimeException("User not found with ID: " + userId);
        }
    }
}
