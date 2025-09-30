//package com.jobplatform1.Service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import com.jobplatform1.DTO.AuthResponse;
//import com.jobplatform1.DTO.LoginRequest;
//import com.jobplatform1.DTO.RegisterRequest;
//import com.jobplatform1.Entity.User;
//import com.jobplatform1.Repository.UserRepository;
//import com.jobplatform1.Security.JWTUtil;
//
//@Service
//public class AuthService {
//
//	@Autowired   
//	private UserRepository userRepository;
//	
//	@Autowired
//	private JWTUtil jwtutil;
//	
//	@Autowired
//	private PasswordEncoder passwordEncoder;
//
//	
//	public AuthResponse register (RegisterRequest request) {
//		User user = new User();
//	
//		user.setName(request.name);
//		user.setEmail(request.email);
//		user.setPassword(PasswordEncoder.encode(request.password));
//		//user.setPassword(PasswordEncoder.encode(request.password));
//		
//		user.setRole(request.role);
		
//		userRepository.save(user);
//		
//		String token = jwtutil.generateTokan( user.getEmail(),user.getRole().name());
//		 return  new AuthResponse(token);
//		 
//		
//		
//	}
//	public AuthResponse login(LoginRequest request) {
//		
//		User user = userRepository.findByEmail(request.email).orElseThrow(() -> new RuntimeException("User not found"));
//		
//		if (passwordEncoder.matches(rawPassword, encodedPassword)) { // ✅ Correct
//
//			 throw new RuntimeException("Invalid credentials");
//		 
//		
//			String tokan = jwtutil.generateTokan(user.getEmail(), user.getRole().name());
//			return new AuthResponse(tokan);
//		}
//		
//	
//}

package com.jobplatform1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jobplatform1.DTO.AuthResponse;
import com.jobplatform1.DTO.LoginRequest;
import com.jobplatform1.DTO.RegisterRequest;
import com.jobplatform1.Entity.Admin;
import com.jobplatform1.Entity.Employee;
import com.jobplatform1.Entity.Recruiter;
import com.jobplatform1.Entity.User;
import com.jobplatform1.Enum.Role;
import com.jobplatform1.Repository.AdminRepository;
import com.jobplatform1.Repository.EmployeeRepository;
import com.jobplatform1.Repository.RecruiterRepository;
import com.jobplatform1.Repository.UserRepository;
import com.jobplatform1.Security.JWTUtil;




@Service
public class AuthService {

	@Autowired
	public UserRepository userRepository;
	
	@Autowired
	private EmployeeRepository emprepo;
	
	@Autowired
	private RecruiterRepository recruiterRepo;
	
	@Autowired
	private AdminRepository adminRepo;

	@Autowired
	private JWTUtil jwtUtil;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	public AuthResponse register(RegisterRequest request) {
		User user = new User();
		 user.setName(request.name);
		 user.setEmail(request.email);
		 user.setPassword(passwordEncoder.encode(request.password));
		 user.setRole(request.role);
		 userRepository.save(user);
		 //if - else segregation
		 if (request.role == Role.EMPLOYEE) {
			 Employee emp = new Employee();
			 emp.setUser(user);
			 emprepo.save(emp);
			 
		 }else if(request.role == Role.RECRUITER) {
			 Recruiter recr = new Recruiter();
			 recr.setUser(user);
			 recruiterRepo.save(recr); 
			 
			  
		 } else if(request.role == Role.ADMIN) {
			 Admin admin = new Admin();
			 admin.setUser(user);
			 adminRepo.save(admin);
		 }
		 
		 String token = jwtUtil.generateToken( user.getEmail(),user.getRole().name());
		 return  new AuthResponse(token);
		 
		  
	 }
	 
	 public AuthResponse login(LoginRequest request) {
		 
		 User user = userRepository.findByEmail(request.email).orElseThrow(() -> new RuntimeException("User not found"));
		 
		 
		 if(!passwordEncoder.matches(request.password, user.getPassword()))
			 throw new RuntimeException("Invalid credentials");
		 
		 String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
		 return new AuthResponse(token);	 
		 
	 }
}
