package com.sbs.service;

import com.sbs.dto.request.PlanRequest;
import com.sbs.dto.response.PlanResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PlanService {

    PlanResponse createPlan(PlanRequest request);

    Page<PlanResponse> getPlans(Pageable pageable);

    PlanResponse getPlanById(Long id);

    PlanResponse updatePlan(Long id, PlanRequest request);

    void deletePlan(Long id);

}
