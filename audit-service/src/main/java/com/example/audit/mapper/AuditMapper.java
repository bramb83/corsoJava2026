package com.example.audit.mapper;

import org.mapstruct.Mapper;

import com.example.audit.dto.AuditRequest;
import com.example.audit.entity.AuditLog;

@Mapper(componentModel = "spring")
public interface AuditMapper {

    AuditLog toEntity(AuditRequest request);
}