package com.booking.backend.controller;

import com.booking.backend.dto.CreatePaymentRequest;
import com.booking.backend.dto.PaymentResponse;
import com.booking.backend.exception.DomainException;
import com.booking.backend.service.PaymentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> create(@Valid @RequestBody CreatePaymentRequest request,
                                                  Principal principal,
                                                  HttpServletRequest servletRequest) {
        String actor = principal == null ? "system" : principal.getName();
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.create(request, actor, servletRequest));
    }

    @PostMapping("/{paymentId}/confirm")
    public ResponseEntity<PaymentResponse> confirm(@PathVariable UUID paymentId,
                                                   Principal principal,
                                                   HttpServletRequest servletRequest) {
        String actor = principal == null ? "system" : principal.getName();
        return ResponseEntity.ok(paymentService.confirm(paymentId, actor, servletRequest));
    }

    @PostMapping("/webhook")
    public ResponseEntity<Map<String, String>> webhook(@RequestBody String payload,
                                                       @RequestHeader(name = "X-Signature", required = false) String signature) {
        if (!paymentService.verifyWebhookSignature(payload, signature)) {
            throw new DomainException(HttpStatus.UNAUTHORIZED, "INVALID_SIGNATURE", "Webhook signature is invalid");
        }
        return ResponseEntity.ok(Map.of("status", "accepted"));
    }
}

