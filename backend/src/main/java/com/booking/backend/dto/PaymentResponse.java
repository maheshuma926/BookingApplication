package com.booking.backend.dto;

import com.booking.backend.domain.PaymentStatus;
import java.math.BigDecimal;
import java.util.UUID;

public record PaymentResponse(UUID id, UUID bookingId, BigDecimal amount, String currency, PaymentStatus status) {
}

