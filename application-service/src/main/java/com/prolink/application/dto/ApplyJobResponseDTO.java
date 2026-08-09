package com.prolink.application.dto;

import java.time.LocalDateTime;

import com.prolink.application.enums.ApplicationStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApplyJobResponseDTO {
	private Long applicationId;
	
	private Long jobId;
	
	private Long userId;
	
	private ApplicationStatus applicationStatus;
	
	private LocalDateTime appliedAt;
	
	private String message;
}
