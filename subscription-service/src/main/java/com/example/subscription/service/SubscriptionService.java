package com.example.subscription.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.subscription.dto.SubscriptionRequest;
import com.example.subscription.entity.AuditOutbox;
import com.example.subscription.entity.Subscription;
import com.example.subscription.mapper.SubscriptionMapper;
import com.example.subscription.repository.AuditOutboxRepository;
import com.example.subscription.repository.SubscriptionRepository;

@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final AuditOutboxRepository auditOutboxRepository;
    private final SubscriptionMapper subscriptionMapper;

    public SubscriptionService(SubscriptionRepository subscriptionRepository,
                               AuditOutboxRepository auditOutboxRepository,
                               SubscriptionMapper subscriptionMapper) {
        this.subscriptionRepository = subscriptionRepository;
        this.auditOutboxRepository = auditOutboxRepository;
        this.subscriptionMapper = subscriptionMapper;
    }

    public Subscription create(SubscriptionRequest request) {

        Subscription subscription = subscriptionMapper.toEntity(request);

        Subscription savedSubscription = subscriptionRepository.save(subscription);

        AuditOutbox outbox = new AuditOutbox();
        outbox.setAction("CREATE_SUBSCRIPTION");
        outbox.setUsername(savedSubscription.getCustomerName());
        outbox.setCreatedAt(LocalDateTime.now());
        outbox.setSent(false);

        auditOutboxRepository.save(outbox);

        return savedSubscription;
    }

    public List<Subscription> findAll() {
        return subscriptionRepository.findAll();
    }

    public Subscription findById(Long id) {
        return subscriptionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Subscription non trovata: " + id));
    }
}