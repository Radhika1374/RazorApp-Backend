package com.aja.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.aja.DTO.LoginDTO;
import com.aja.DTO.RegisterDTO;
import com.aja.DTO.UserDTO;
import com.aja.entity.Role;
import com.aja.entity.Status;
import com.aja.entity.User;
import com.aja.repo.UserRepository;
import com.aja.service.UserService;
@Service
public class UserServiceImplementation implements UserService {
@Autowired
 private UserRepository userRepo;
@Autowired
private PasswordEncoder passwordEncoder;
	
	
	public User mapToUser(UserDTO userDTO) {
		User user=new User();
		user.setName(userDTO.getName());
		user.setEmail(userDTO.getEmail());
		user.setPhone(userDTO.getPhone());
		return user;
	}
	
	UserDTO mapToDTO(User user) {
		
		UserDTO dto=new UserDTO();
		dto.setId(user.getId());
		dto.setName(user.getName());
		dto.setEmail(user.getEmail());
		dto.setPhone(user.getPhone());
		dto.setRole(user.getRole().name());
		dto.setStatus(user.getStatus().name());
		return dto;
	}

//	------REGISTER------------------------------
	@Override
	public UserDTO register(RegisterDTO registerDTO) {
		// TODO Auto-generated method stub
		
		// check if user already exists
		
		if(userRepo.findByEmail(registerDTO.getEmail()).isPresent()) {
			
			throw new RuntimeException("User already exists with email :"+registerDTO.getEmail());
		}
		
		User user=new User();
		user.setName(registerDTO.getName());
		user.setEmail(registerDTO.getEmail());
		user.setPhone(registerDTO.getPhone());
		
		//-----------encrypt password---
		user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
		
		//---default values---
		user.setRole(Role.USER);
		user.setStatus(Status.ACTIVE);
		User savedUser = userRepo.save(user);
		
		return mapToDTO(savedUser);
	}

	//===============Login========
	@Override
	public UserDTO login(LoginDTO loginDTO) {
		// TODO Auto-generated method stub
		User user = userRepo.findByEmail(loginDTO.getEmail()).orElseThrow(()->new RuntimeException("User not found"));
		
		//check password
		if(!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid credentials");
		}
		
		//==========status check
		if(user.getStatus()!=Status.ACTIVE) {
			throw new RuntimeException("User account is not active");
			
		}
		return mapToDTO(user);
	}

	//=============GetBY Id====
	@Override
	public UserDTO getUserById(Long id) {
		// TODO Auto-generated method stub
		User user = userRepo.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
		
		
		return mapToDTO(user);
	}

}
