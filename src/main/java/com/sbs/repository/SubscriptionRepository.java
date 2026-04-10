package com.sbs.repository;

import com.sbs.entity.Subscription;
import com.sbs.enums.SubscriptionStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long>,
        JpaSpecificationExecutor<Subscription> {

    Page<Subscription> findByStatus(SubscriptionStatus status, Pageable pageable);

    @Query("SELECT s FROM Subscription s WHERE s.customer.id = :customerId")
    Page<Subscription> findByCustomerId(Long customerId, Pageable pageable);

    //    For DashboardResponse
    @Query("SELECT COUNT(s) FROM Subscription s WHERE s.status = 'ACTIVE'")
    Long countActiveSubscriptions();

}
