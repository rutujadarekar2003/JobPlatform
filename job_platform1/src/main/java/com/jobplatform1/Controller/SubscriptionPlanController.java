package com.jobplatform1.Controller;

import com.jobplatform1.DTO.SubscriptionPlanDTO;
import com.jobplatform1.Service.SubscriptionPlanService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscription-plans")
public class SubscriptionPlanController {

    @Autowired
    private SubscriptionPlanService planService;

    // ✅ Create or update a plan
    @PostMapping("/save")
    public ResponseEntity<SubscriptionPlanDTO> createOrUpdatePlan(@RequestBody SubscriptionPlanDTO dto) {
        return ResponseEntity.ok(planService.savePlan(dto));
    }

    // ✅ Get all plans
    @GetMapping("/list")
    public ResponseEntity<List<SubscriptionPlanDTO>> getAllPlans() {
        return ResponseEntity.ok(planService.getAllPlans());
    }

    // ✅ Get plan by ID
    @GetMapping("/{id}")
    public ResponseEntity<SubscriptionPlanDTO> getPlanById(@PathVariable Long id) {
        return ResponseEntity.ok(planService.getPlanById(id));
    }

    // ✅ Delete plan
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlan(@PathVariable Long id) {
        planService.deletePlan(id);
        return ResponseEntity.noContent().build();
    }
}

