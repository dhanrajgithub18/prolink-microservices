package com.prolink.recruitment.dto;

import java.time.LocalDateTime;

import com.prolink.recruitment.enums.ExperienceLevel;
import com.prolink.recruitment.enums.JobType;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateJobRequestDTO {
	
	@NotBlank
	private String jobTitle;
	
	@NotBlank
	private String companyName;
	
	@NotBlank
	private String location;
	
	@NotBlank
	private String description;
	
	@NotBlank
	private String qualification;
	
	
	@Enumerated(EnumType.STRING)
	private ExperienceLevel experienceLevel;
	

	@Enumerated(EnumType.STRING)
	private JobType jobType;
	
	private LocalDateTime applicationDeadline;
	
	@NotBlank
	private String industry;
}
