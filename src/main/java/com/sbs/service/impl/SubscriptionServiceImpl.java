package com.sbs.service.impl;

import com.sbs.dto.request.SubscriptionRequest;
import com.sbs.dto.response.SubscriptionResponse;
import com.sbs.entity.Customer;
import com.sbs.entity.Plan;
import com.sbs.entity.Subscription;
import com.sbs.enums.BillingCycle;
import com.sbs.enums.SubscriptionStatus;
import com.sbs.exception.BadRequestException;
import com.sbs.exception.ResourceNotFoundException;
import com.sbs.mapper.SubscriptionMapper;
import com.sbs.repository.CustomerRepository;
import com.sbs.repository.PlanRepository;
import com.sbs.repository.SubscriptionRepository;
import com.sbs.service.SubscriptionService;
import com.sbs.specification.SubscriptionSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final CustomerRepository customerRepository;
    private final PlanRepository planRepository;
    private final SubscriptionMapper subscriptionMapper;

    @Override
    public SubscriptionResponse create(SubscriptionRequest request) {

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        Plan plan = planRepository.findById(request.getPlanId())
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found"));

        Subscription sub = new Subscription();
        sub.setCustomer(customer);
        sub.setPlan(plan);
        sub.setStatus(SubscriptionStatus.ACTIVE);
        sub.setEndDate(LocalDateTime.now());

        // Business logic: set end date based on billing cycle
        if (plan.getBillingCycle() == BillingCycle.MONTHLY) {
            sub.setEndDate(LocalDateTime.now().plusMonths(1));
        } else {
            sub.setEndDate(LocalDateTime.now().plusYears(1));
        }

        sub.setCreatedAt(LocalDateTime.now());

        return subscriptionMapper.toResponse(subscriptionRepository.save(sub));
    }


    @Override
    public Page<SubscriptionResponse> getSubscriptions(SubscriptionStatus status,
                                                       Long customerId,
                                                       Pageable pageable) {

        Specification<Subscription> spec = Specification
                .where(SubscriptionSpecification.hasStatus(status))
                .and(SubscriptionSpecification.hasCustomerId(customerId));

        return subscriptionRepository.findAll(spec, pageable)
                .map(subscriptionMapper::toResponse);
    }

    @Override
    public SubscriptionResponse getById(Long id) {
        Subscription subscription = subscriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subscription not found with id: " + id));

        return subscriptionMapper.toResponse(subscription);
    }

    @Override
    public SubscriptionResponse update(Long id, SubscriptionRequest request) {
        Subscription s = subscriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subscription not found with id " + id));

        s.setStatus(request.getStatus());
        s.setUpdatedAt(LocalDateTime.now());

        return subscriptionMapper.toResponse(subscriptionRepository.save(s));
    }

    @Override
    public SubscriptionResponse cancelSubscription(Long id) {
        Subscription sub = subscriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subscription not found with id " + id));

        if (sub.getStatus() == SubscriptionStatus.CANCELLED) {
            throw new BadRequestException("Subscription already cancelled");
        }

        sub.setStatus(SubscriptionStatus.CANCELLED);
        sub.setEndDate(LocalDateTime.now());
        sub.setUpdatedAt(LocalDateTime.now());

        return subscriptionMapper.toResponse(subscriptionRepository.save(sub));
    }

    @Override
    public void delete(Long id) {

        if (!subscriptionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Subscription not found with id: " + id);
        }

        subscriptionRepository.deleteById(id);
    }

}
