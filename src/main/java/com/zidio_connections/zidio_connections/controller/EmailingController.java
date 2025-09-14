package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.EmailingRequestDTO;
import com.zidio_connections.zidio_connections.service.EmailingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/notifications")
public class EmailingController {
    @Autowired
    private EmailingService emailingService;

    @PostMapping("/emailing")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_RECRUITER')")
    public ResponseEntity<?> sendEmail(@Valid @RequestBody EmailingRequestDTO request) {
        try {
            emailingService.sendEmail(request);
            return ResponseEntity.ok("Email sent successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Failed to send email: " + e.getMessage());
        }
    }
}
