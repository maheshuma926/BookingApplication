package com.booking.backend.service;

import com.booking.backend.domain.IdempotencyRecord;
import com.booking.backend.repository.IdempotencyRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class IdempotencyService {

    private final IdempotencyRecordRepository idempotencyRecordRepository;

    public IdempotencyService(IdempotencyRecordRepository idempotencyRecordRepository) {
        this.idempotencyRecordRepository = idempotencyRecordRepository;
    }

    @Transactional
    public boolean register(String key, String path) {
        if (idempotencyRecordRepository.findByKeyValue(key).isPresent()) {
            return false;
        }
        IdempotencyRecord record = new IdempotencyRecord();
        record.setKeyValue(key);
        record.setRequestPath(path);
        idempotencyRecordRepository.save(record);
        return true;
    }
}

