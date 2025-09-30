package com.jobplatform1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobplatform1.Entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long>{

	Employee findByEmail(String email);
	//Employee save(Employee emp);
}
