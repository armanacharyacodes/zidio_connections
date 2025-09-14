package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.SubscriptionResponseDTO;
import com.zidio_connections.zidio_connections.entity.Subscription;
import com.zidio_connections.zidio_connections.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepo;

    public SubscriptionResponseDTO getActiveSubscription(Long userId) {
        Subscription sub = subscriptionRepo.findByUserIdAndActiveTrue(userId)
                .orElseThrow(() -> new RuntimeException("No active subscription"));

        if (sub.getEndDate().isBefore(LocalDateTime.now())) {
            sub.setActive(false);
            subscriptionRepo.save(sub);
            throw new RuntimeException("No active subscription");
        }
        return new SubscriptionResponseDTO(
                sub.getId(),
                sub.getUserId(),
                sub.getPlan().getName(),
                sub.getStartDate(),
                sub.getEndDate(),
                sub.isActive());
    }

    public List<SubscriptionResponseDTO> getSubscriptionsByUser(Long userId) {
        return subscriptionRepo.findByUserId(userId).stream()
                .map(s -> new SubscriptionResponseDTO(
                        s.getId(),
                        s.getUserId(),
                        s.getPlan().getName(),
                        s.getStartDate(),
                        s.getEndDate(),
                        s.isActive()
                ))
                .toList();
    }
}

