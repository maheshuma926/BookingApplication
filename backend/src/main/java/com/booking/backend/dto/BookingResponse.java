package com.booking.backend.dto;

import com.booking.backend.domain.BookingStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record BookingResponse(
        UUID id,
        String customerId,
        BigDecimal amount,
        String currency,
        BookingStatus status,
        Instant createdAt
) {
}

