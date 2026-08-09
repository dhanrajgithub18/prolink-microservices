package com.prolink.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterDTO {
	@NotBlank(message = "First name is required")
	private String firstName;

	@NotBlank(message = "Last name is required")
    private String lastName;

	@NotBlank(message = "Email is required")
	@Email
    private String email;

	@NotBlank
	@Pattern(
		regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$",
		message = "Password must contain at least 8 characters, one uppercase, one digit and one special character."
	)
    private String password;

	@NotBlank
    private String confirmPassword;

    private String phoneNumber; // Optional if your registration includes it
}
