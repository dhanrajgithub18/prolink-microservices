package com.prolink.user.service;

import com.prolink.user.dto.LoginRequestDTO;
import com.prolink.user.dto.LoginResponseDTO;
import com.prolink.user.dto.ProfileSetupDTO;
import com.prolink.user.dto.ProfileSetupResponseDTO;
import com.prolink.user.dto.UserRegisterDTO;
import com.prolink.user.dto.UserRegisterResponseDTO;
import com.prolink.user.dto.UserResponseDTO;

public interface UserService {
	UserRegisterResponseDTO registerUser(UserRegisterDTO registerRequest);
	
	LoginResponseDTO login(LoginRequestDTO loginRequest);
	
	ProfileSetupResponseDTO profileSetup(Long userId, ProfileSetupDTO profileRequest);
	
	UserResponseDTO getUserById(Long userId);
}
