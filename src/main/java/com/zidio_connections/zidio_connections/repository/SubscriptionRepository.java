package com.zidio_connections.zidio_connections.repository;

import com.zidio_connections.zidio_connections.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    List<Subscription> findByUserId(Long userId);

    Optional<Subscription> findByUserIdAndActiveTrue(Long userId);

    Long countByActiveTrue();
}
