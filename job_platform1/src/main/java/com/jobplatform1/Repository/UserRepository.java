package com.jobplatform1.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobplatform1.Entity.User;

public interface UserRepository extends JpaRepository<User , Long> {
	Optional<User>findByEmail(String email);

}
