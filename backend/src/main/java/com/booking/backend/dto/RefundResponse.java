package com.booking.backend.dto;

import com.booking.backend.domain.RefundStatus;
import java.math.BigDecimal;
import java.util.UUID;

public record RefundResponse(UUID id, UUID paymentId, BigDecimal amount, String currency, RefundStatus status) {
}

