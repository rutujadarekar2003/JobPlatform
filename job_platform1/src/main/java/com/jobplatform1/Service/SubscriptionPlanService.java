package com.jobplatform1.Service;

import com.jobplatform1.DTO.SubscriptionPlanDTO;
import com.jobplatform1.Entity.SubscriptionPlan;
import com.jobplatform1.Repository.SubscriptionPlanRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SubscriptionPlanService {

    @Autowired
    private SubscriptionPlanRepository planRepository;

    // Save or update a subscription plan
    public SubscriptionPlanDTO savePlan(SubscriptionPlanDTO dto) {
        SubscriptionPlan plan = toEntity(dto);
        SubscriptionPlan saved = planRepository.save(plan);
        return toDTO(saved);
    }

    // Get all plans
    public List<SubscriptionPlanDTO> getAllPlans() {
        return planRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Get plan by ID
    public SubscriptionPlanDTO getPlanById(Long id) {
        Optional<SubscriptionPlan> optional = planRepository.findById(id);
        if (!optional.isPresent()) {
            throw new RuntimeException("Subscription Plan not found with ID: " + id);
        }
        return toDTO(optional.get());
    }

    // Delete plan by ID
    public void deletePlan(Long id) {
        if (!planRepository.existsById(id)) {
            throw new RuntimeException("Plan not found with ID: " + id);
        }
        planRepository.deleteById(id);
    }

    // =======================
    // DTO ↔ Entity Conversion
    // =======================

    private SubscriptionPlanDTO toDTO(SubscriptionPlan plan) {
        return new SubscriptionPlanDTO(
                plan.getId(),
                plan.getName(),
                plan.getMaxJob(),
                plan.getMaxProfile(),
                plan.getValidityDays(),
                plan.getPrices()
        );
    }

    private SubscriptionPlan toEntity(SubscriptionPlanDTO dto) {
        SubscriptionPlan plan = new SubscriptionPlan();
        plan.setId(dto.getId());
        plan.setName(dto.getName());
        plan.setMaxJob(dto.getMaxjob());
        plan.setMaxProfile(dto.getMaxProfiles());
        plan.setValidityDays(dto.getValidityDays());
        plan.setPrices(dto.getPrices());
        return plan;
    }
}
