package com.example.audit.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.audit.dto.AuditRequest;
import com.example.audit.entity.AuditLog;
import com.example.audit.mapper.AuditMapper;
import com.example.audit.repository.AuditLogRepository;

@Service
public class AuditLogService {

    private final AuditLogRepository repository;
    private final AuditMapper auditMapper;

    public AuditLogService(AuditLogRepository repository,
                           AuditMapper auditMapper) {
        this.repository = repository;
        this.auditMapper = auditMapper;
    }

    public AuditLog save(AuditRequest request) {

        AuditLog log = auditMapper.toEntity(request);
        log.setTimestamp(LocalDateTime.now());

        return repository.save(log);
    }

    public List<AuditLog> findAll() {
        return repository.findAll();
    }
}