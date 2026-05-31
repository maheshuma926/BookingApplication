package com.booking.backend.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.booking.backend.audit.AuditService;
import com.booking.backend.domain.Booking;
import com.booking.backend.domain.BookingStatus;
import com.booking.backend.dto.BookingResponse;
import com.booking.backend.dto.CreateBookingRequest;
import com.booking.backend.mapper.BookingMapper;
import com.booking.backend.repository.BookingRepository;
import java.math.BigDecimal;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private AuditService auditService;

    private BookingService bookingService;

    @BeforeEach
    void setup() {
        bookingService = new BookingService(bookingRepository, new BookingMapper(), auditService);
    }

    @Test
    void createShouldPersistBookingAndReturnResponse() {
        Booking persisted = new Booking();
        persisted.setId(UUID.randomUUID());
        persisted.setCustomerId("cust-1");
        persisted.setAmount(new BigDecimal("20.00"));
        persisted.setCurrency("USD");
        persisted.setStatus(BookingStatus.PENDING);

        when(bookingRepository.save(any(Booking.class))).thenReturn(persisted);

        BookingResponse response = bookingService.create(
                new CreateBookingRequest("cust-1", new BigDecimal("20.00"), "USD"),
                "user",
                null
        );

        assertThat(response.customerId()).isEqualTo("cust-1");
        assertThat(response.status()).isEqualTo(BookingStatus.PENDING);
        assertThat(response.currency()).isEqualTo("USD");
    }
}

