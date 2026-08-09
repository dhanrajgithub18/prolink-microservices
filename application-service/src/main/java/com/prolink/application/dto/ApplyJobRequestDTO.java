package com.prolink.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
	
@Data
public class ApplyJobRequestDTO {
	
	@NotNull
	private Long jobId;
	
	@NotNull
	private Long userId;
	
	@NotBlank
	private String resumeUrl;
	
	@NotBlank
	private String coverLetterUrl;
}
