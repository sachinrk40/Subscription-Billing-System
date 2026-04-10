package com.sbs.repository;

import com.sbs.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanRepository extends JpaRepository<Plan, Long> {

//    Page<Plan> findByBillingCycle(BillingCycle billingCycle, Pageable pageable);

    boolean existsByName(String name);

}