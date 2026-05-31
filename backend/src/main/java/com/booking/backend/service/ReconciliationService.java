package com.booking.backend.service;

import java.time.Instant;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ReconciliationService {

    public Map<String, Object> currentStatus() {
        return Map.of(
                "status", "HEALTHY",
                "lastCheckedAt", Instant.now().toString(),
                "mismatches", 0
        );
    }
}

