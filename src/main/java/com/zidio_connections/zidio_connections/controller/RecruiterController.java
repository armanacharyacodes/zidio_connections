package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.RecruiterDTO;
import com.zidio_connections.zidio_connections.entity.Recruiter;
import com.zidio_connections.zidio_connections.service.RecruiterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/recruiters")
public class RecruiterController {

    @Autowired
    private RecruiterService recruiterService;

    @PostMapping(value = "/createRecruiterProfile/{userId}")
    @PreAuthorize("hasAnyRole('ROLE_RECRUITER','ROLE_ADMIN')")
    public ResponseEntity<Recruiter> createOrUpdateRecruiterProfile(@PathVariable Long userId,
                                                                    @RequestBody RecruiterDTO recruiterDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(recruiterService.createOrUpdateRecruiterProfile(userId, recruiterDTO));
    }

    @GetMapping(value = "/getRecruiterProfile/{userId}")
    @PreAuthorize("hasAnyRole('ROLE_APPLIER','ROLE_RECRUITER','ROLE_ADMIN')")
    public ResponseEntity<?> getRecruiterProfile(@PathVariable Long userId,
                                                 Authentication authentication) {
        System.out.println("Authenticated user: " + authentication.getName());
        System.out.println("Authorities: " + authentication.getAuthorities());

        try {
            Recruiter recruiter = recruiterService.getByUserId(userId);
            return ResponseEntity.ok(recruiter);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Recruiter not found with userId: " + userId);
        }
    }

    @GetMapping(value = "/getRecruiterByEmail")
    @PreAuthorize("hasAnyRole('ROLE_APPLIER','ROLE_RECRUITER','ROLE_ADMIN')")
    public ResponseEntity<?> getRecruiterByEmail(@RequestParam String email,
                                                 Authentication authentication) {
        System.out.println("Authenticated user: " + authentication.getName());
        System.out.println("Authorities: " + authentication.getAuthorities());
        System.out.println("Requested email: " + email);

        try {
            Recruiter recruiter = recruiterService.getRecruiterByEmail(email.trim());
            return ResponseEntity.ok(recruiter);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Recruiter not found with email: " + email);
        }
    }

    @GetMapping("/getAllRecruiters")
    @PreAuthorize("hasAnyRole('ROLE_RECRUITER','ROLE_ADMIN')")
    public ResponseEntity<List<Recruiter>> getAllRecruiters() {
        return ResponseEntity.ok(recruiterService.getAllRecruiters());
    }

    @DeleteMapping("deleteRecruiter/{id}")
    @PreAuthorize("hasAnyRole('ROLE_RECRUITER','ROLE_ADMIN')")
    public ResponseEntity<String> deleteRecruiter(@PathVariable Long id) {
        recruiterService.deleteRecruiter(id);
        return ResponseEntity.ok("Recruiter deleted");
    }
}