package com.jobplatform1.Entity;

import javax.persistence.*;

import com.jobplatform1.Enum.Role;

@Entity
@Table(name = "admins")
public class Admin {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String email;
	
	@Enumerated(EnumType.STRING)  // Store Role as string instead of ordinal
    @Column(nullable = false)
	private Role role;
	
	@Column(nullable = false) 
	private boolean active= true;
	
	@OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name ="user_id" , nullable=false)
    private User user;
	
	public Admin() {}
	public Admin(Long id, String email, Role role, boolean active) {

		this.id = id;
		this.email = email;
		this.role = role;
		this.active = active;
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
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}

	
}
