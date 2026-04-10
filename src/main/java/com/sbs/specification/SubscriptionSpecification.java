package com.sbs.specification;

// BONUS: Specification Support (Dynamic Filtering)

import com.sbs.entity.Subscription;
import com.sbs.enums.SubscriptionStatus;
import org.springframework.data.jpa.domain.Specification;

public class SubscriptionSpecification {

    public static Specification<Subscription> hasStatus(SubscriptionStatus status) {
        return (root, query, cb) ->
                status == null ? null : cb.equal(root.get("status"), status);
    }

    public static Specification<Subscription> hasCustomerId(Long customerId) {
        return (root, query, cb) ->
                customerId == null ? null : cb.equal(root.get("customer").get("id"), customerId);
    }
}