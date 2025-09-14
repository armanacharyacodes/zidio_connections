package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.SubscriptionPlanRequestDTO;
import com.zidio_connections.zidio_connections.dto.SubscriptionPlanResponseDTO;
import com.zidio_connections.zidio_connections.entity.SubscriptionPlan;
import com.zidio_connections.zidio_connections.repository.SubPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionPlanService {
    private final SubPlanRepository subPlanRepository;

    public SubscriptionPlanResponseDTO createPlan(SubscriptionPlanRequestDTO dto) {
        SubscriptionPlan plan = new SubscriptionPlan(null, dto.getName(), dto.getDescription(),
                dto.getPrice(), dto.getCurrency(), dto.getDurationDays());
        SubscriptionPlan saved = subPlanRepository.save(plan);
        return new SubscriptionPlanResponseDTO(saved.getId(), saved.getName(), saved.getDescription(),
                saved.getPrice(), saved.getCurrency(), saved.getDurationDays());
    }

    public List<SubscriptionPlanResponseDTO> getAllPlans() {
        return subPlanRepository.findAll().stream()
                .map(p -> new SubscriptionPlanResponseDTO(p.getId(), p.getName(), p.getDescription(),
                        p.getPrice(), p.getCurrency(), p.getDurationDays()))
                .toList();
    }

    public SubscriptionPlanResponseDTO getPlanById(Long id) {
        SubscriptionPlan plan = subPlanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan not found"));
        return new SubscriptionPlanResponseDTO(plan.getId(), plan.getName(), plan.getDescription(),
                plan.getPrice(), plan.getCurrency(), plan.getDurationDays());
    }
}