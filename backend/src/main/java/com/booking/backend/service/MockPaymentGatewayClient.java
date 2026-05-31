package com.booking.backend.service;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MockPaymentGatewayClient implements PaymentGatewayClient {

    private final String webhookSecret;

    public MockPaymentGatewayClient(@Value("${app.payment.webhook-secret}") String webhookSecret) {
        this.webhookSecret = webhookSecret;
    }

    @Override
    public boolean authorize(UUID paymentId) {
        return paymentId != null;
    }

    @Override
    public boolean validateWebhookSignature(String payload, String signature) {
        if (signature == null || signature.isBlank()) {
            return false;
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(webhookSecret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] hashed = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
            StringBuilder expected = new StringBuilder();
            for (byte b : hashed) {
                expected.append(String.format("%02x", b));
            }
            return expected.toString().equals(signature);
        } catch (Exception e) {
            return false;
        }
    }
}

