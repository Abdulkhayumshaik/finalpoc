package com.cg.example.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.example.dto.AppUserDTO;
import com.cg.example.model.AppUser;
import com.cg.example.repository.UserRepository;


@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public AppUserDTO createuser(AppUser user) {
		AppUser  saved = userRepository.save(user);
		
		return mapToDTO(saved);
	}
	
	public List<AppUserDTO> getAllUsers(){
		return userRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	private AppUserDTO mapToDTO(AppUser user) {
		return new AppUserDTO(user.getId(),user.getUserName(),user.getRole(),user.getPassword());
	}

	public AppUserDTO getUserByid(Long id) {
		return userRepository.findById(id).map(this::mapToDTO).orElseThrow(()->new RuntimeException("User Not found with id"+ id));
		
	}

	
	
	/*
	 * public UserDetails loadUserByUsername(String userName) throws
	 * UsernameNotFoundException {
	 * 
	 * AppUser user = userRepository.findByUserName(userName);
	 * System.out.println(" ");
	 * System.out.println("--------Inside App User Service IMP ---------- ");
	 * System.out.println(" Arg :- "+userName);
	 * System.out.println(" From Database "+user);
	 * 
	 * return new CustomUserDetails(); }
	 */
	 
	 
	
}
