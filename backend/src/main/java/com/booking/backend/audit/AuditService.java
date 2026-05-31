package com.booking.backend.audit;

import com.booking.backend.repository.AuditEventRepository;
import jakarta.servlet.http.HttpServletRequest;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

@Service
public class AuditService {

    private final AuditEventRepository auditEventRepository;

    public AuditService(AuditEventRepository auditEventRepository) {
        this.auditEventRepository = auditEventRepository;
    }

    public void record(HttpServletRequest request,
                       String actorType,
                       String actorId,
                       String action,
                       String resourceType,
                       String resourceId,
                       String outcome,
                       String reasonCode) {
        AuditEvent event = new AuditEvent();
        event.setActorType(actorType);
        event.setActorId(actorId);
        event.setAction(action);
        event.setResourceType(resourceType);
        event.setResourceId(resourceId);
        event.setOutcome(outcome);
        event.setReasonCode(reasonCode);
        event.setRequestId(MDC.get("correlationId"));
        event.setIpHash(hashSafe(request.getRemoteAddr()));
        event.setUserAgentHash(hashSafe(request.getHeader("User-Agent")));

        auditEventRepository.save(event);
    }

    private String hashSafe(String value) {
        if (value == null) {
            return null;
        }
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(value.getBytes(StandardCharsets.UTF_8));
            StringBuilder builder = new StringBuilder();
            for (byte b : bytes) {
                builder.append(String.format("%02x", b));
            }
            return builder.toString();
        } catch (NoSuchAlgorithmException e) {
            return "hash_error";
        }
    }
}

