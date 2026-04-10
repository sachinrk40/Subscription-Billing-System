package com.sbs.mapper;

import com.sbs.dto.request.PlanRequest;
import com.sbs.dto.response.PlanResponse;
import com.sbs.entity.Plan;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class PlanMapper {

//    PlanRequest(DTO) to Plan(Entity)
    public Plan toEntity(PlanRequest planRequest) {
        return Plan.builder()
                .name(planRequest.getName())
                .price(planRequest.getPrice())
                .description(planRequest.getDescription())
                .billingCycle(planRequest.getBillingCycle())
                .build();
    }

//    Plan(Entity) to PlanResponse(DTO)
    public PlanResponse toResponse(Plan plan) {
        return PlanResponse.builder()
                .id(plan.getId())
                .name(plan.getName())
                .price(plan.getPrice())
                .description(plan.getDescription())
                .billingCycle(plan.getBillingCycle())
                .build();
    }

    public void updateEntity(Plan plan, PlanRequest request) {
        plan.setName(request.getName());
        plan.setDescription(request.getDescription());
        plan.setPrice(request.getPrice());
        plan.setBillingCycle(request.getBillingCycle());
        plan.setUpdatedAt(LocalDateTime.now());

    }

}
