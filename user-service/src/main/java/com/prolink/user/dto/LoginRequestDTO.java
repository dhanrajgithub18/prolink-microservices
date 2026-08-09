package com.prolink.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class LoginRequestDTO {

	@NotBlank(message = "Email is requried")
	@Email
	private String email;
	
	@NotBlank(message = "Enter password")
	private String password;
}
