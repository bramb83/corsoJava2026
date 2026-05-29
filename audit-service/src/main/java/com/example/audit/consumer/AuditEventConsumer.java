package com.example.audit.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.audit.dto.AuditEvent;
import com.example.audit.dto.AuditRequest;
import com.example.audit.service.AuditLogService;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class AuditEventConsumer {

    private final AuditLogService auditLogService;
    private final ObjectMapper objectMapper;

    public AuditEventConsumer(AuditLogService auditLogService,
                              ObjectMapper objectMapper) {
        this.auditLogService = auditLogService;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(
            topics = "audit-topic",
            groupId = "audit-service-group-v3"
    )
    public void consume(String payload) {

        try {
            System.out.println(">>> Messaggio Kafka ricevuto: " + payload);

            AuditEvent event = objectMapper.readValue(payload, AuditEvent.class);

            AuditRequest request = new AuditRequest();
            request.setAction(event.getAction());
            request.setUsername(event.getUsername());

            auditLogService.save(request);

            System.out.println("Audit event salvato su MongoDB: " + event);

        } catch (Exception e) {
            System.err.println("Errore consumo messaggio Kafka: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}