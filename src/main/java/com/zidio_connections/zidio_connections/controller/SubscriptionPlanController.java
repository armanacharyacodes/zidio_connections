package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.SubscriptionPlanRequestDTO;
import com.zidio_connections.zidio_connections.dto.SubscriptionPlanResponseDTO;
import com.zidio_connections.zidio_connections.service.SubscriptionPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
@RequiredArgsConstructor
public class SubscriptionPlanController {
    private final SubscriptionPlanService planService;

    @PostMapping("/createPlans")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_RECRUITER','ROLE_APPLIER')")
    public ResponseEntity<SubscriptionPlanResponseDTO> createPlan(@RequestBody SubscriptionPlanRequestDTO dto) {
        return ResponseEntity.ok(planService.createPlan(dto));
    }

    @GetMapping("/getAllPlans")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_RECRUITER','ROLE_APPLIER')")
    public ResponseEntity<List<SubscriptionPlanResponseDTO>> getAllPlans() {
        return ResponseEntity.ok(planService.getAllPlans());
    }

    @GetMapping("/getPlansById/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_RECRUITER','ROLE_APPLIER')")
    public ResponseEntity<SubscriptionPlanResponseDTO> getPlanById(@PathVariable Long id) {
        return ResponseEntity.ok(planService.getPlanById(id));
    }

}
