package com.sbs.service;

import com.sbs.dto.request.SubscriptionRequest;
import com.sbs.dto.response.SubscriptionResponse;
import com.sbs.enums.SubscriptionStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SubscriptionService {

    SubscriptionResponse create(SubscriptionRequest request);

    Page<SubscriptionResponse> getSubscriptions(SubscriptionStatus status,
                                                Long customerId,
                                                Pageable pageable);

    SubscriptionResponse getById(Long id);

    SubscriptionResponse update(Long id, SubscriptionRequest request);

    SubscriptionResponse cancelSubscription(Long id);

    void delete(Long id);

}