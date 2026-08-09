package com.prolink.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfileSetupDTO {
	private String profilePictureUrl;
	private String headline;
	private String currentPosition;
	private String currentCompany;
	private Integer experienceYears;
	private String location;
	private String about;
}
