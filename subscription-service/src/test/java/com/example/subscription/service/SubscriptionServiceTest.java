package com.example.subscription.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.subscription.dto.SubscriptionRequest;
import com.example.subscription.entity.AuditOutbox;
import com.example.subscription.entity.Subscription;
import com.example.subscription.mapper.SubscriptionMapper;
import com.example.subscription.repository.AuditOutboxRepository;
import com.example.subscription.repository.SubscriptionRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SubscriptionServiceTest {

    @Mock
    private SubscriptionRepository subscriptionRepository;

    @Mock
    private AuditOutboxRepository auditOutboxRepository;

    @Mock
    private SubscriptionMapper subscriptionMapper;

    @InjectMocks
    private SubscriptionService subscriptionService;

    @Test
    void create_shouldSaveSubscriptionAndCreateOutboxRecord() {

        SubscriptionRequest request = new SubscriptionRequest();
        request.setCustomerName("Mario Rossi");
        request.setPlan("PRO");
        request.setMonthlyPrice(29.99);

        Subscription mappedSubscription = new Subscription();
        mappedSubscription.setCustomerName("Mario Rossi");
        mappedSubscription.setPlan("PRO");
        mappedSubscription.setMonthlyPrice(29.99);

        Subscription savedSubscription = new Subscription();
        savedSubscription.setId(1L);
        savedSubscription.setCustomerName("Mario Rossi");
        savedSubscription.setPlan("PRO");
        savedSubscription.setMonthlyPrice(29.99);

        when(subscriptionMapper.toEntity(request)).thenReturn(mappedSubscription);
        when(subscriptionRepository.save(mappedSubscription)).thenReturn(savedSubscription);

        Subscription result = subscriptionService.create(request);

        assertEquals(1L, result.getId());
        assertEquals("Mario Rossi", result.getCustomerName());
        assertEquals("PRO", result.getPlan());
        assertEquals(29.99, result.getMonthlyPrice());

        verify(subscriptionMapper).toEntity(request);
        verify(subscriptionRepository).save(mappedSubscription);

        ArgumentCaptor<AuditOutbox> outboxCaptor = ArgumentCaptor.forClass(AuditOutbox.class);

        verify(auditOutboxRepository).save(outboxCaptor.capture());

        AuditOutbox capturedOutbox = outboxCaptor.getValue();

        assertEquals("CREATE_SUBSCRIPTION", capturedOutbox.getAction());
        assertEquals("Mario Rossi", capturedOutbox.getUsername());
        assertFalse(capturedOutbox.isSent());
    }
}