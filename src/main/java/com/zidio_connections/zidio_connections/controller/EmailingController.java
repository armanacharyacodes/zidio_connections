package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.EmailingRequestDTO;
import com.zidio_connections.zidio_connections.service.EmailingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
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
    public ResponseEntity<String> sendEmail(@Valid @RequestBody EmailingRequestDTO request) {
        return ResponseEntity.ok(emailingService.sendEmail(request));
    }

    @GetMapping("/emailingCheck")
    public String emailingCheck() {
        return "Emailing Controller";
    }
}
