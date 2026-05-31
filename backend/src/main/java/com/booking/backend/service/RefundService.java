package com.booking.backend.service;

import com.booking.backend.audit.AuditService;
import com.booking.backend.domain.Refund;
import com.booking.backend.domain.RefundStatus;
import com.booking.backend.dto.CreateRefundRequest;
import com.booking.backend.dto.RefundResponse;
import com.booking.backend.repository.RefundRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RefundService {

    private final RefundRepository refundRepository;
    private final AuditService auditService;

    public RefundService(RefundRepository refundRepository, AuditService auditService) {
        this.refundRepository = refundRepository;
        this.auditService = auditService;
    }

    @Transactional
    public RefundResponse create(CreateRefundRequest request, String actor, HttpServletRequest servletRequest) {
        Refund refund = new Refund();
        refund.setPaymentId(request.paymentId());
        refund.setAmount(request.amount());
        refund.setCurrency(request.currency());
        refund.setStatus(RefundStatus.REQUESTED);

        Refund saved = refundRepository.save(refund);
        auditService.record(servletRequest, "user", actor, "REFUND_REQUEST", "refund", saved.getId().toString(), "success", null);

        return new RefundResponse(saved.getId(), saved.getPaymentId(), saved.getAmount(), saved.getCurrency(), saved.getStatus());
    }
}

