package com.aja.service;

import com.aja.DTO.LoginDTO;
import com.aja.DTO.RegisterDTO;
import com.aja.DTO.UserDTO;

public interface UserService {
	
	UserDTO register(RegisterDTO registerDTO);
	
	UserDTO login(LoginDTO loginDTO);
	
	UserDTO getUserById(Long id);
	
	
	

}
