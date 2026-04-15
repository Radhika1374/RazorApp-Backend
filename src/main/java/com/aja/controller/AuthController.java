package com.aja.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aja.DTO.LoginDTO;
import com.aja.DTO.RegisterDTO;
import com.aja.DTO.UserDTO;
import com.aja.service.impl.UserServiceImplementation;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	@Autowired
private	UserServiceImplementation userServiceImpl;
	@PostMapping("/register")
public	UserDTO register(@RequestBody RegisterDTO registerDTO) {
		return userServiceImpl.register(registerDTO);
		
	}
	
//======================login==============
	@PostMapping("/login")
	public UserDTO login(@RequestBody LoginDTO loginDTO) {
		return userServiceImpl.login(loginDTO);
	}
	
	//========== get profile
	@GetMapping("/profile/{id}")
	public UserDTO getProfile(@PathVariable Long id) {
		return userServiceImpl.getUserById(id);
	}
}
