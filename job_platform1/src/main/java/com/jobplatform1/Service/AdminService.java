package com.jobplatform1.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.jobplatform1.DTO.AdminDTO;
import com.jobplatform1.DTO.SystemStatusDTO;
import com.jobplatform1.DTO.UserStatusUpdateDTO;
import com.jobplatform1.Entity.Admin;
import com.jobplatform1.Entity.User;
import com.jobplatform1.Enum.Role;
import com.jobplatform1.Repository.AdminRepository;
import com.jobplatform1.Repository.UserRepository;



@Service
public class AdminService {

	@Autowired
	private AdminRepository adminRepository;
	
	@Autowired
    private UserRepository userRepository;
	
	
	public List<AdminDTO>getAllUsers(){
		return adminRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
	}
	
	public List<AdminDTO>getUserByRole(Role role){
		return adminRepository.findByRole(null).stream().map(this::toDTO).collect(Collectors.toList());
	}
	
	public AdminDTO updateUserStatus(UserStatusUpdateDTO dto) {
		
		Optional<Admin>optional = adminRepository.findById(dto.getUserId());
		if(!optional.isPresent()) {
			throw new RuntimeException("User Not Found");
		}
		
		Admin user = optional.get();
		user.setActive(dto.active);
		adminRepository.save(user);
		
		return toDTO(user);
	}
	
	public SystemStatusDTO getSystemStatus() {
		int totalUsers = (int)adminRepository.count();
		int totalEmployees = (int)adminRepository.count();
		int totalRecruiters  = (int)adminRepository.count();
		int totalJobPosts = (int)adminRepository.count();
		int totalApplications  = (int)adminRepository.count();
		
		SystemStatusDTO status =  new SystemStatusDTO();
		status.setTotalUsers(totalUsers);
		status.setTotalEmployee(totalEmployees);
		status.setTotalRecruiters(totalRecruiters);
		status.setTotalJobPosts(totalJobPosts);
		status.setTotalApplication(totalApplications);
		
		return status;
	}

//	private AdminDTO toDTO(Admin admin) {
//		// TODO Auto-generated method stub
//		AdminDTO dto = new AdminDTO();
//		dto.setId(admin.getId());
//		dto.setEmail(admin.getEmail());
//		dto.setRole(admin.getRole());
//		dto.setActive(admin.isActive());
//		return null;
//	}

	private AdminDTO toDTO(Admin admin) {
	    AdminDTO dto = new AdminDTO();
	    dto.setId(admin.getId());
	    dto.setEmail(admin.getEmail());
	    dto.setRole(admin.getRole());
	    dto.setActive(admin.isActive());
	    dto.setUserId(admin.getUser().getId());

	    return dto;
	}
	public AdminDTO saveAdmin(AdminDTO adminDTO) {
	    Admin admin = new Admin();
	    admin.setEmail(adminDTO.getEmail());
	    admin.setRole(adminDTO.getRole());
	    admin.setActive(adminDTO.isActive());

	    User user = userRepository.findById(adminDTO.getUserId())
	        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
	    admin.setUser(user);

	    Admin savedAdmin = adminRepository.save(admin);
	    return toDTO(savedAdmin);
	}


}
