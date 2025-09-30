package com.jobplatform1.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.jobplatform1.Entity.Admin;
import com.jobplatform1.Enum.Role;


public interface AdminRepository extends JpaRepository<Admin, Long>{

	// Find all admins with a specific role
    List<Admin> findByRole(Role role);
	//Optional<Admin>findById(Long id);
}
