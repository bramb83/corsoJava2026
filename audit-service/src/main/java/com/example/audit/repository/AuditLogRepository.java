package com.example.audit.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.audit.entity.AuditLog;

public interface AuditLogRepository extends MongoRepository<AuditLog, String> {
}