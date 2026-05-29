package com.example.subscription.service;

import java.util.List;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.subscription.entity.AuditOutbox;
import com.example.subscription.repository.AuditOutboxRepository;

@Service
public class AuditOutboxScheduler {

    private static final String AUDIT_TOPIC = "audit-topic";

    private final AuditOutboxRepository auditOutboxRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public AuditOutboxScheduler(AuditOutboxRepository auditOutboxRepository,
                                KafkaTemplate<String, String> kafkaTemplate) {
        this.auditOutboxRepository = auditOutboxRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedDelay = 10000)
    public void retryPendingAudits() {

        List<AuditOutbox> pendingAudits = auditOutboxRepository.findBySentFalse();

        if (pendingAudits.isEmpty()) {
            return;
        }

        System.out.println("Audit outbox - record da pubblicare su Kafka: " + pendingAudits.size());

        for (AuditOutbox outbox : pendingAudits) {

            try {
                String payload = "{"
                        + "\"action\":\"" + outbox.getAction() + "\","
                        + "\"username\":\"" + outbox.getUsername() + "\""
                        + "}";

                System.out.println("Payload Kafka: " + payload);

                kafkaTemplate.send(AUDIT_TOPIC, String.valueOf(outbox.getId()), payload).get();

                outbox.setSent(true);
                auditOutboxRepository.save(outbox);

                System.out.println("Audit pubblicato su Kafka. Outbox id: " + outbox.getId());

            } catch (Exception e) {
                System.err.println("Errore pubblicazione Kafka. Outbox id: "
                        + outbox.getId()
                        + " - errore: "
                        + e.getMessage());

                e.printStackTrace();
            }
        }
    }
}