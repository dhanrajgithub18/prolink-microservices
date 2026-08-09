package com.prolink.application.service;

import java.util.List;

import com.prolink.application.dto.ApplyJobRequestDTO;
import com.prolink.application.dto.ApplyJobResponseDTO;
import com.prolink.application.enums.ApplicationStatus;

public interface ApplicationService {

	ApplyJobResponseDTO applyJob(ApplyJobRequestDTO request);
	
	List<ApplyJobResponseDTO> getApplicationsByUser(Long userId);
	
	List<ApplyJobResponseDTO> getApplicationsByJob(Long jobId);
	
	ApplyJobResponseDTO getApplicationById(Long applicationId);
	
	ApplyJobResponseDTO  withdrawApplication(Long applicationId);

	ApplyJobResponseDTO  updateApplicationStatus(Long applicationId, ApplicationStatus status);
}
