package com.sbs.service.impl;

import com.sbs.dto.request.PlanRequest;
import com.sbs.dto.response.PlanResponse;
import com.sbs.entity.Plan;
import com.sbs.exception.BadRequestException;
import com.sbs.exception.ResourceNotFoundException;
import com.sbs.mapper.PlanMapper;
import com.sbs.repository.PlanRepository;
import com.sbs.service.PlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlanServiceImpl implements PlanService {

    private final PlanRepository repo;
    private final PlanMapper mapper;

    @Override
    public PlanResponse createPlan(PlanRequest request) {

        if (repo.existsByName(request.getName())) {
            throw new BadRequestException("Plan already exists");
        }

        Plan plan = mapper.toEntity(request);
        return mapper.toResponse(repo.save(plan));
    }


    @Override
    public Page<PlanResponse> getPlans(Pageable pageable) {
        return repo.findAll(pageable)
                .map(mapper::toResponse);
    }

    @Override
    public PlanResponse getPlanById(Long id) {
        Plan plan = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found with id: " + id));
        return mapper.toResponse(plan);
    }

    @Override
    public PlanResponse updatePlan(Long id, PlanRequest request) {
        Plan plan = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found with id: " + id));

        mapper.updateEntity(plan, request);
        return mapper.toResponse(repo.save(plan));
    }

    @Override
    public void deletePlan(Long id) {

        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Plan not found");
        }

        repo.deleteById(id);
    }

}
