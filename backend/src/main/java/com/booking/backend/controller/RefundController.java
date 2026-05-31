package com.booking.backend.controller;

import com.booking.backend.dto.CreateRefundRequest;
import com.booking.backend.dto.RefundResponse;
import com.booking.backend.service.RefundService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.security.Principal;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/refunds")
public class RefundController {

    private final RefundService refundService;

    public RefundController(RefundService refundService) {
        this.refundService = refundService;
    }

    @PostMapping
    public ResponseEntity<RefundResponse> create(@Valid @RequestBody CreateRefundRequest request,
                                                 Principal principal,
                                                 HttpServletRequest servletRequest) {
        String actor = principal == null ? "system" : principal.getName();
        return ResponseEntity.status(HttpStatus.CREATED).body(refundService.create(request, actor, servletRequest));
    }
}

