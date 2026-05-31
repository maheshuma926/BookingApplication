package com.booking.backend.mapper;

import com.booking.backend.domain.Booking;
import com.booking.backend.dto.BookingResponse;
import org.springframework.stereotype.Component;

@Component
public class BookingMapper {

    public BookingResponse toResponse(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getCustomerId(),
                booking.getAmount(),
                booking.getCurrency(),
                booking.getStatus(),
                booking.getCreatedAt()
        );
    }
}

