package com.booking.backend.service;

import java.util.UUID;

public interface PaymentGatewayClient {

    boolean authorize(UUID paymentId);

    boolean validateWebhookSignature(String payload, String signature);
}

