package com.example.subscription.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.subscription.entity.AuditOutbox;

public interface AuditOutboxRepository extends JpaRepository<AuditOutbox, Long> {

    List<AuditOutbox> findBySentFalse();
}