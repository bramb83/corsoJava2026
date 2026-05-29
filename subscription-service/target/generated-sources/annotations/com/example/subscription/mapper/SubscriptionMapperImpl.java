package com.example.subscription.mapper;

import com.example.subscription.dto.SubscriptionRequest;
import com.example.subscription.entity.Subscription;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-25T16:08:13+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_241 (Oracle Corporation)"
)
@Component
public class SubscriptionMapperImpl implements SubscriptionMapper {

    @Override
    public Subscription toEntity(SubscriptionRequest request) {
        if ( request == null ) {
            return null;
        }

        Subscription subscription = new Subscription();

        subscription.setCustomerName( request.getCustomerName() );
        subscription.setPlan( request.getPlan() );
        subscription.setMonthlyPrice( request.getMonthlyPrice() );

        return subscription;
    }
}
