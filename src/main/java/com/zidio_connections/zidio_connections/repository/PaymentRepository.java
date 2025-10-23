package com.zidio_connections.zidio_connections.repository;

import com.zidio_connections.zidio_connections.entity.Payment;
import com.zidio_connections.zidio_connections.enums.PaymentStatus;
import com.zidio_connections.zidio_connections.enums.PaymentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByUserId(Long userId);

    Optional<Payment> findByTransactionId(String transactionId);

    List<Payment> findByStatus(PaymentStatus status);

    List<Payment> findByPaymentType(PaymentType paymentType);

    List<Payment> findByUserIdAndStatus(Long userId, PaymentStatus status);

    boolean existsByTransactionId(String transactionId);

    @Query("SELECT COUNT(DISTINCT p.userId) FROM Payment p")
    Long countDistinctUserId();

    @Query("SELECT SUM(p.amount) FROM Payment p")
    Double sumAmount();
}

