package com.prolink.user.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.prolink.user.dto.LoginRequestDTO;
import com.prolink.user.dto.LoginResponseDTO;
import com.prolink.user.dto.ProfileSetupDTO;
import com.prolink.user.dto.ProfileSetupResponseDTO;
import com.prolink.user.dto.UserRegisterDTO;
import com.prolink.user.dto.UserRegisterResponseDTO;
import com.prolink.user.dto.UserResponseDTO;
import com.prolink.user.entity.User;
import com.prolink.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final ModelMapper modelMapper;
	
	public UserServiceImpl(UserRepository userRepository, ModelMapper modelMapper) {
		this.userRepository = userRepository;
		this.modelMapper = modelMapper;
	}
	
	@Override
	public UserRegisterResponseDTO registerUser(UserRegisterDTO registerRequest) {
		// TODO Auto-generated method stub
		if(userRepository.existsByEmail(registerRequest.getEmail())){
			// TODO: Replace RuntimeException with EmailAlreadyExistsException
			throw new RuntimeException("Email already registered");
		}
//		EmailAlreadyExistsException
		if(!registerRequest.getPassword().equals(registerRequest.getConfirmPassword())) {
			throw new RuntimeException("Enter correct matching password");
		}
		
//		DTO -> Entity
		User user = modelMapper.map(registerRequest, User.class);
		

		User savedUser = userRepository.save(user);
		
//		Entity -> DTO return 
		return modelMapper.map(savedUser, UserRegisterResponseDTO.class);
	}

	@Override
	public LoginResponseDTO login(LoginRequestDTO loginRequest) {
		// TODO Auto-generated method stub
		User user = userRepository.findByEmail(loginRequest.getEmail())
				.orElseThrow(() -> new RuntimeException("User not found"));
		
		if(!user.getPassword().equals(loginRequest.getPassword())) {
			throw new RuntimeException("Invalid password");
		}
		return new LoginResponseDTO("Login successful",
	            user.getId());
	}

	@Override
	public ProfileSetupResponseDTO profileSetup(Long userId, ProfileSetupDTO profileRequest) {
		// TODO Auto-generated method stub
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("User not found"));
		user.setCurrentCompany(profileRequest.getCurrentCompany());
		user.setProfilePictureUrl(profileRequest.getProfilePictureUrl());
		user.setExperienceYears(profileRequest.getExperienceYears());
		user.setLocation(profileRequest.getLocation());
		user.setCurrentPosition(profileRequest.getCurrentPosition());
		user.setHeadline(profileRequest.getHeadline());
		
		User savedUser = userRepository.save(user);
		
		return modelMapper.map(savedUser, ProfileSetupResponseDTO.class);
	}

	@Override
	public UserResponseDTO getUserById(Long userId) {
		// TODO Auto-generated method stub
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
		
		return modelMapper.map(user, UserResponseDTO.class);
	}
}
