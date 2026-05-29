package com.example.subscription.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.subscription.dto.SubscriptionRequest;
import com.example.subscription.entity.Subscription;
import com.example.subscription.service.SubscriptionService;

@RestController
public class SubscriptionController {

    private final SubscriptionService service;

    public SubscriptionController(SubscriptionService service) {
        this.service = service;
    }

    @PostMapping("/subscriptions")
    public Subscription create(@Valid @RequestBody SubscriptionRequest request) {
        return service.create(request);
    }

    @GetMapping("/subscriptions")
    public List<Subscription> findAll() {
        return service.findAll();
    }

    @GetMapping("/subscriptions/{id}")
    public Subscription findById(@PathVariable Long id) {
        return service.findById(id);
    }
}