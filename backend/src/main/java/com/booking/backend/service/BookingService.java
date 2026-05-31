package com.booking.backend.service;

import com.booking.backend.audit.AuditService;
import com.booking.backend.domain.Booking;
import com.booking.backend.domain.BookingStatus;
import com.booking.backend.dto.BookingResponse;
import com.booking.backend.dto.CreateBookingRequest;
import com.booking.backend.mapper.BookingMapper;
import com.booking.backend.repository.BookingRepository;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;
    private final AuditService auditService;

    public BookingService(BookingRepository bookingRepository, BookingMapper bookingMapper, AuditService auditService) {
        this.bookingRepository = bookingRepository;
        this.bookingMapper = bookingMapper;
        this.auditService = auditService;
    }

    @Transactional(readOnly = true)
    public List<BookingResponse> findAll() {
        return bookingRepository.findAll().stream().map(bookingMapper::toResponse).toList();
    }

    @Transactional
    public BookingResponse create(CreateBookingRequest request, String actor, HttpServletRequest servletRequest) {
        Booking booking = new Booking();
        booking.setCustomerId(request.customerId());
        booking.setAmount(request.amount());
        booking.setCurrency(request.currency());
        booking.setStatus(BookingStatus.PENDING);

        Booking saved = bookingRepository.save(booking);
        auditService.record(servletRequest, "user", actor, "BOOKING_CREATE", "booking", saved.getId().toString(), "success", null);
        return bookingMapper.toResponse(saved);
    }
}

