package com.jobplatform1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobplatform1.Entity.SubscriptionPlan;

public interface SubscriptionPlanRepository extends JpaRepository<SubscriptionPlan, Long> {
  
}
