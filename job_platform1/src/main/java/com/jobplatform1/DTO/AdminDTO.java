package com.jobplatform1.DTO;


import com.jobplatform1.Enum.Role;

public class AdminDTO {

	public Long id;
	public String email;
	public Role  role;
	public boolean active;
	private Long userId;
	
	
	public AdminDTO() {}


	public AdminDTO(Long id, String email, Role role, boolean active, Long userId) {
		super();
		this.id = id;
		this.email = email;
		this.role = role;
		this.active = active;
		this.userId = userId;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public Role getRole() {
		return role;
	}


	public void setRole(Role role) {
		this.role = role;
	}


	public boolean isActive() {
		return active;
	}


	public void setActive(boolean active) {
		this.active = active;
	}


	public Long getUserId() {
		return userId;
	}


	public void setUserId(Long userId) {
		this.userId = userId;
	}
	
	
	

	
	
}
