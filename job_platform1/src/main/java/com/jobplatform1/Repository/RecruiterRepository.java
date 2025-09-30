package com.jobplatform1.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobplatform1.Entity.Recruiter;

public interface RecruiterRepository extends JpaRepository<Recruiter, Long>{

	Optional<Recruiter> findByRecruiterEmail(String recruiterEmail);
}
