package com.example.subscription.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.example.subscription.repository.SubscriptionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Integration test base.
 * Verifica che il contesto Spring Boot si avvii correttamente
 * e che il repository JPA venga creato dal container Spring.
 */
@SpringBootTest
class SubscriptionServiceApplicationTests {

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Test
    void contextLoads() {
        assertNotNull(subscriptionRepository);
    }
}