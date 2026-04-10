package com.sbs.mapper;

import com.sbs.dto.response.SubscriptionResponse;
import com.sbs.entity.Subscription;
import org.springframework.stereotype.Component;

@Component
public class SubscriptionMapper {

//    Subscription(Entity) to SubscriptionResponse(DTO)
    public SubscriptionResponse toResponse(Subscription sub) {
        return SubscriptionResponse.builder()

                .id(sub.getId())

                .customerId(sub.getCustomer().getId())
                .customerName(sub.getCustomer().getName())

                .planId(sub.getPlan().getId())
                .planName(sub.getPlan().getName())

                .status(sub.getStatus())
                .startDate(sub.getStartDate())
                .endDate(sub.getEndDate())

                .build();
    }
}
