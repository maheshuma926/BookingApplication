package com.booking.backend.service;

import com.booking.backend.audit.AuditService;
import com.booking.backend.domain.Payment;
import com.booking.backend.domain.PaymentStatus;
import com.booking.backend.dto.CreatePaymentRequest;
import com.booking.backend.dto.PaymentResponse;
import com.booking.backend.exception.DomainException;
import com.booking.backend.repository.PaymentRepository;
import jakarta.servlet.http.HttpServletRequest;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentGatewayClient paymentGatewayClient;
    private final AuditService auditService;

    public PaymentService(PaymentRepository paymentRepository, PaymentGatewayClient paymentGatewayClient, AuditService auditService) {
        this.paymentRepository = paymentRepository;
        this.paymentGatewayClient = paymentGatewayClient;
        this.auditService = auditService;
    }

    @Transactional
    public PaymentResponse create(CreatePaymentRequest request, String actor, HttpServletRequest servletRequest) {
        Payment payment = new Payment();
        payment.setBookingId(request.bookingId());
        payment.setAmount(request.amount());
        payment.setCurrency(request.currency());
        payment.setStatus(PaymentStatus.INITIATED);

        Payment saved = paymentRepository.save(payment);
        auditService.record(servletRequest, "user", actor, "PAYMENT_INITIATE", "payment", saved.getId().toString(), "success", null);
        return toResponse(saved);
    }

    @Transactional
    public PaymentResponse confirm(UUID paymentId, String actor, HttpServletRequest servletRequest) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new DomainException(HttpStatus.NOT_FOUND, "PAYMENT_NOT_FOUND", "Payment not found"));

        boolean authorized = paymentGatewayClient.authorize(paymentId);
        payment.setStatus(authorized ? PaymentStatus.CAPTURED : PaymentStatus.FAILED);
        Payment saved = paymentRepository.save(payment);

        auditService.record(servletRequest, "user", actor, "PAYMENT_CONFIRM", "payment", paymentId.toString(),
                authorized ? "success" : "failure", authorized ? null : "GATEWAY_AUTH_FAILED");

        return toResponse(saved);
    }

    public boolean verifyWebhookSignature(String payload, String signature) {
        return paymentGatewayClient.validateWebhookSignature(payload, signature);
    }

    private PaymentResponse toResponse(Payment payment) {
        return new PaymentResponse(payment.getId(), payment.getBookingId(), payment.getAmount(), payment.getCurrency(), payment.getStatus());
    }
}

