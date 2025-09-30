package com.jobplatform1.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobplatform1.Entity.PaidSubscription;

public interface PaidSubscriptionRepository extends JpaRepository<PaidSubscription, Long>{
	List<PaidSubscription>findByRecruiterId(Long recruiterId);
	List<PaidSubscription>findByEmployeeId(Long employeeId);
	List<PaidSubscription>findByUserEmail(String userEmail);
	List<PaidSubscription>findAll();
	Optional<PaidSubscription> findById(Long id);

}
