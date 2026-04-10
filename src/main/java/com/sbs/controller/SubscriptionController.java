package com.sbs.controller;

import com.sbs.dto.request.SubscriptionRequest;
import com.sbs.dto.response.SubscriptionResponse;
import com.sbs.enums.SubscriptionStatus;
import com.sbs.service.SubscriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @PostMapping
    public SubscriptionResponse create(@Valid @RequestBody SubscriptionRequest request) {
        return subscriptionService.create(request);
    }

    @GetMapping
    public Page<SubscriptionResponse> getSubscriptions(
                                @RequestParam(required = false) SubscriptionStatus status,
                                @RequestParam(required = false) Long customerId,
                                Pageable pageable) {
        return subscriptionService.getSubscriptions(status, customerId, pageable);
    }

    @GetMapping("/{id}")
    public SubscriptionResponse getById(@PathVariable Long id) {
        return subscriptionService.getById(id);
    }

    @PutMapping("/{id}")
    public SubscriptionResponse update(@PathVariable Long id,
                                       @RequestBody SubscriptionRequest request) {
        return subscriptionService.update(id, request);
    }

    @PutMapping("/{id}/cancel")
    public SubscriptionResponse cancel(@PathVariable Long id) {
        return subscriptionService.cancelSubscription(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        subscriptionService.delete(id);
        return "Subscription deleted successfully";
    }
}
