package com.cg.example.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.example.model.AppUser;
import com.cg.example.model.Role;

@Repository
public interface UserRepository extends JpaRepository<AppUser, Long> {
	
	List<AppUser> findByRole(Role role);
	
	AppUser findByUserName(String userName);

	
}
