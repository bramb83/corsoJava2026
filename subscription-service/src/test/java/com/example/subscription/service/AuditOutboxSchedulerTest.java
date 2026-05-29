package com.example.subscription.service;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;

import com.example.subscription.dto.AuditEvent;
import com.example.subscription.entity.AuditOutbox;
import com.example.subscription.repository.AuditOutboxRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.util.concurrent.ListenableFuture;
import org.springframework.util.concurrent.SettableListenableFuture;

@ExtendWith(MockitoExtension.class)
class AuditOutboxSchedulerTest {

    @Mock
    private AuditOutboxRepository auditOutboxRepository;

    @Mock
    private KafkaTemplate<String, AuditEvent> kafkaTemplate;

    @InjectMocks
    private AuditOutboxScheduler scheduler;

    @Test
    void retryPendingAudits_whenNoPendingAudits_shouldDoNothing() {

        when(auditOutboxRepository.findBySentFalse())
                .thenReturn(Collections.emptyList());

        scheduler.retryPendingAudits();

        verify(kafkaTemplate, never()).send(
                any(String.class),
                any(String.class),
                any(AuditEvent.class)
        );
    }

    @Test
    void retryPendingAudits_whenKafkaIsAvailable_shouldSendEventAndMarkAsSent() {

        AuditOutbox outbox = new AuditOutbox();
        outbox.setId(1L);
        outbox.setAction("CREATE_SUBSCRIPTION");
        outbox.setUsername("Mario Rossi");
        outbox.setSent(false);

        when(auditOutboxRepository.findBySentFalse())
                .thenReturn(Collections.singletonList(outbox));

        SettableListenableFuture<SendResult<String, AuditEvent>> future =
                new SettableListenableFuture<>();
        future.set(null);

        when(kafkaTemplate.send(
                eq("audit-topic"),
                eq("1"),
                any(AuditEvent.class)
        )).thenReturn(future);

        scheduler.retryPendingAudits();

        verify(kafkaTemplate).send(
                eq("audit-topic"),
                eq("1"),
                any(AuditEvent.class)
        );

        assertTrue(outbox.isSent());

        verify(auditOutboxRepository).save(outbox);
    }

    @Test
    void retryPendingAudits_whenKafkaIsNotAvailable_shouldKeepOutboxAsNotSent() {

        AuditOutbox outbox = new AuditOutbox();
        outbox.setId(2L);
        outbox.setAction("CREATE_SUBSCRIPTION");
        outbox.setUsername("Cliente Outbox");
        outbox.setSent(false);

        when(auditOutboxRepository.findBySentFalse())
                .thenReturn(Collections.singletonList(outbox));

        SettableListenableFuture<SendResult<String, AuditEvent>> future =
                new SettableListenableFuture<>();
        future.setException(new RuntimeException("Kafka non disponibile"));

        when(kafkaTemplate.send(
                eq("audit-topic"),
                eq("2"),
                any(AuditEvent.class)
        )).thenReturn(future);

        scheduler.retryPendingAudits();

        verify(kafkaTemplate).send(
                eq("audit-topic"),
                eq("2"),
                any(AuditEvent.class)
        );

        verify(auditOutboxRepository, never()).save(outbox);
    }
}