package com.example.audit.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.audit.dto.AuditRequest;
import com.example.audit.entity.AuditLog;
import com.example.audit.service.AuditLogService;

@RestController
@RequestMapping("/api/audit")
public class AuditLogController {

    private final AuditLogService service;

    public AuditLogController(AuditLogService service) {
        this.service = service;
    }

    @PostMapping
    public AuditLog create(@Valid @RequestBody AuditRequest request) {
        return service.save(request);
    }

    @GetMapping
    public List<AuditLog> getAll() {
        return service.findAll();
    }
}