package com.example.audit.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "audit_logs")
public class AuditLog {

    @Id
    private String id;

    private String action;

    private String username;

    private LocalDateTime timestamp;
}