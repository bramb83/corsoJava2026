package com.example.subscription.mapper;

import org.mapstruct.Mapper;

import com.example.subscription.dto.SubscriptionRequest;
import com.example.subscription.entity.Subscription;

@Mapper(componentModel = "spring")
public interface SubscriptionMapper {

    Subscription toEntity(SubscriptionRequest request);
}