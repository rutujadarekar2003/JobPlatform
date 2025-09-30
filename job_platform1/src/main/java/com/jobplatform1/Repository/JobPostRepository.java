package com.jobplatform1.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobplatform1.Entity.JobPost;
import com.jobplatform1.Enum.JobType;

@Repository
public interface JobPostRepository extends JpaRepository<JobPost, Long> {

//	List<JobPost>findByCompanyName(String companyName);
//	List<JobPost>findByJobTitle(String jobTitle);
//	List<JobPost>findByJobType(JobType jobType);
//	List<JobPost>findByJobLocation(String jobLocation);
//	List<JobPost>findByPostedByRecruiter(String postedByRecruiter);
//
//	List<JobPost>findAll();
	
	List<JobPost> findByCompanyName(String companyName);
    List<JobPost> findByJobTitle(String jobTitle);
    List<JobPost> findByJobType(JobType jobType);
    List<JobPost> findByJobLocation(String jobLocation);
    List<JobPost> findByRecruiterEmail(String recruiterEmail);  // ✅ fixed
}