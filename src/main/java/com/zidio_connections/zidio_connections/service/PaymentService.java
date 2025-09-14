package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.PaymentRequestDTO;
import com.zidio_connections.zidio_connections.dto.PaymentResponseDTO;
import com.zidio_connections.zidio_connections.entity.Payment;
import com.zidio_connections.zidio_connections.entity.Subscription;
import com.zidio_connections.zidio_connections.entity.SubscriptionPlan;
import com.zidio_connections.zidio_connections.enums.PaymentStatus;
import com.zidio_connections.zidio_connections.enums.PaymentType;
import com.zidio_connections.zidio_connections.repository.PaymentRepository;
import com.zidio_connections.zidio_connections.repository.SubPlanRepository;
import com.zidio_connections.zidio_connections.repository.SubscriptionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepo;
    private final SubscriptionRepository subscriptionRepo;
    private final SubPlanRepository planRepo;

    @Transactional
    public PaymentResponseDTO processPayment(PaymentRequestDTO dto) {
        SubscriptionPlan plan = planRepo.findById(dto.getPlanId())
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        Payment payment = new Payment();
        payment.setUserId(dto.getUserId());
        payment.setPlan(plan);
        payment.setAmount(plan.getPrice());
        payment.setCurrency(plan.getCurrency());
        payment.setPaymentType(dto.getPaymentType());
        payment.setStatus(PaymentStatus.PENDING);
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setTimeStamp(LocalDateTime.now());

        Payment saved = paymentRepo.save(payment);

        saved.setStatus(PaymentStatus.SUCCESS);
        paymentRepo.save(saved);

        Subscription subscription = new Subscription();
        subscription.setUserId(saved.getUserId());
        subscription.setPlan(plan);
        subscription.setStartDate(LocalDateTime.now());
        subscription.setEndDate(LocalDateTime.now().plusDays(plan.getDurationDays()));
        subscription.setActive(true);
        subscriptionRepo.save(subscription);

        return new PaymentResponseDTO(
                saved.getTransactionId(),
                saved.getStatus(),
                saved.getAmount(),
                saved.getCurrency());
    }

    public List<PaymentResponseDTO> getPaymentsByUser(Long userId) {
        return paymentRepo.findByUserId(userId).stream()
                .map(p -> new PaymentResponseDTO(p.getTransactionId(), p.getStatus(), p.getAmount(), p.getCurrency()))
                .toList();
    }

    public List<PaymentResponseDTO> getPaymentsByStatus(PaymentStatus status) {
        return paymentRepo.findByStatus(status).stream()
                .map(p -> new PaymentResponseDTO(p.getTransactionId(), p.getStatus(), p.getAmount(), p.getCurrency()))
                .toList();
    }

    public List<PaymentResponseDTO> getPaymentsByType(PaymentType type) {
        return paymentRepo.findByPaymentType(type).stream()
                .map(p -> new PaymentResponseDTO(p.getTransactionId(), p.getStatus(), p.getAmount(), p.getCurrency()))
                .toList();
    }

    public List<PaymentResponseDTO> getPaymentsByUserAndStatus(Long userId, PaymentStatus status) {
        return paymentRepo.findByUserIdAndStatus(userId, status).stream()
                .map(p -> new PaymentResponseDTO(p.getTransactionId(), p.getStatus(), p.getAmount(), p.getCurrency()))
                .toList();
    }

    public PaymentResponseDTO getPaymentByTransactionId(String transactionId) {
        Payment payment = paymentRepo.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Payment not found for transaction ID: " + transactionId));

        return new PaymentResponseDTO(
                payment.getTransactionId(),
                payment.getStatus(),
                payment.getAmount(),
                payment.getCurrency()
        );
    }
}
