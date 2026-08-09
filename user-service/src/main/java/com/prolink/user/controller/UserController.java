package com.prolink.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prolink.user.dto.LoginRequestDTO;
import com.prolink.user.dto.LoginResponseDTO;
import com.prolink.user.dto.ProfileSetupDTO;
import com.prolink.user.dto.ProfileSetupResponseDTO;
import com.prolink.user.dto.UserRegisterDTO;
import com.prolink.user.dto.UserRegisterResponseDTO;
import com.prolink.user.dto.UserResponseDTO;
import com.prolink.user.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<UserRegisterResponseDTO> register(@Valid @RequestBody UserRegisterDTO request){
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(userService.registerUser(request));
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO request){
		return ResponseEntity.ok(userService.login(request));
	}
	
	@PutMapping("profile/{userid}")
	public ResponseEntity<ProfileSetupResponseDTO> profileSetup(@PathVariable Long userid, @RequestBody ProfileSetupDTO profileSetupDTO){
		return ResponseEntity.ok(userService.profileSetup(userid, profileSetupDTO));
				
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long userId){
	    return ResponseEntity.ok(userService.getUserById(userId));
	}
}
 