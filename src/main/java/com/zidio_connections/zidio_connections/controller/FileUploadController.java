package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.service.FileUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/upload")
@RequiredArgsConstructor
public class FileUploadController {

    private final FileUploadService fileUploadService;

    @Value("${app.api.key}")
    private String appApiKey;

    @PostMapping("/resume")
    @PreAuthorize("hasRole('ROLE_APPLIER')")
    public ResponseEntity<String> uploadResume(
            @RequestParam("file") MultipartFile file,
            @RequestHeader("X-API-KEY") String apiKey) throws IOException {

        if (!appApiKey.equals(apiKey)) {
            return ResponseEntity.status(403).body("Forbidden: Invalid API Key");
        }
        return ResponseEntity.ok(fileUploadService.uploadFile(file, "resume"));
    }

    @PostMapping("/certificate")
    @PreAuthorize("hasRole('ROLE_APPLIER')")
    public ResponseEntity<String> uploadCertificate(
            @RequestParam("file") MultipartFile file,
            @RequestHeader("X-API-KEY") String apiKey) throws IOException {

        if (!appApiKey.equals(apiKey)) {
            return ResponseEntity.status(403).body("Forbidden: Invalid API Key");
        }
        return ResponseEntity.ok(fileUploadService.uploadFile(file, "certificate"));
    }
}
