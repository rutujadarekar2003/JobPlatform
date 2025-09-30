package com.jobplatform1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobplatform1.DTO.EmployeeDTO;
import com.jobplatform1.Entity.Employee;
import com.jobplatform1.Entity.User;
import com.jobplatform1.Repository.EmployeeRepository;
import com.jobplatform1.Repository.UserRepository;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
    private UserRepository userRepository;
	
	public EmployeeDTO getEmployeeByEmail(String email) {
		Employee emp = employeeRepository.findByEmail(email);
		if(emp==null)
			return null;
		return new EmployeeDTO(
				 emp.getId(), emp.getName(), emp.getEmail(), emp.getPhone(), emp.getQualification(), emp.getResumeURL());
		
		
				      	        	        		
	}
	
	public EmployeeDTO createEmployee(EmployeeDTO dto) {
        // user id पासून User शोधा
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.getUserId()));

        // नवीन employee तयार करा
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setQualification(dto.getQualification());
        employee.setResumeURL(dto.getResumeURL());
        employee.setUser(user);  // User set केला

        // save करा
        Employee saved = employeeRepository.save(employee);

        // परत DTO मध्ये convert करा
        EmployeeDTO response = new EmployeeDTO();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setEmail(saved.getEmail());
        response.setPhone(saved.getPhone());
        response.setQualification(saved.getQualification());
        response.setResumeURL(saved.getResumeURL());
        response.setUserId(saved.getUser().getId());

        return response;
    }
	public EmployeeDTO getEmployeeById(Long id) {
        Employee empl = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        return new EmployeeDTO(empl.getId(),
				empl.getName(),
				empl.getEmail(),
				empl.getPhone(),
				empl.getQualification(),
				empl.getResumeURL());
    }
	
	public EmployeeDTO updateProfile(EmployeeDTO dto) {
//		//if (employeeRepository.existsByEmail(newEmail) && !oldEmail.equals(newEmail)) {
//		    throw new RuntimeException("Email already exists");
//		}
		Employee emp = employeeRepository.findByEmail(dto.email);
		
		if(emp==null) {
			emp = new Employee();
			emp.setEmail(dto.email);
		}
		
		emp.setId(dto.id);
		emp.setName(dto.name);
		emp.setEmail(dto.email);
		emp.setPhone(dto.phone);
		emp.setQualification(dto.qualification);
		emp.setResumeURL(dto.resumeURL);
		
		Employee saved  = employeeRepository.save(emp);
		
		return new EmployeeDTO(
				saved.getId(), saved.getName(), saved.getEmail(), saved.getPhone(), saved.getQualification(), saved.getResumeURL());
	}

	

	

}
