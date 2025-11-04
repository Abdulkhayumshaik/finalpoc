package com.cg.example.dto;

import com.cg.example.model.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppUserDTO {
	
	private Long id;
	private String userName;
	private Role role;
	private String password;

}
