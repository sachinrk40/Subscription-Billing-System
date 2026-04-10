package com.sbs.controller;

import com.sbs.dto.request.PlanRequest;
import com.sbs.dto.response.PlanResponse;
import com.sbs.service.PlanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/plans")
@RequiredArgsConstructor
public class PlanController {

    private final PlanService planService;

    @PostMapping
    public PlanResponse createPlan(@Valid @RequestBody PlanRequest request) {
        return planService.createPlan(request);
    }

    @GetMapping
    public Page<PlanResponse> getPlans(Pageable pageable) {
        return planService.getPlans(pageable);
    }

    @GetMapping("/{id}")
    public PlanResponse getPlanById(@PathVariable Long id) {
        return planService.getPlanById(id);
    }

    @PutMapping("/{id}")
    public PlanResponse updatePlan(@PathVariable Long id,
                                   @Valid @RequestBody PlanRequest request) {
        return planService.updatePlan(id, request);
    }

    @DeleteMapping("/{id}")
    public String deletePlan(@PathVariable Long id) {
        planService.deletePlan(id);
        return "Plan deleted successfully";
    }
}
