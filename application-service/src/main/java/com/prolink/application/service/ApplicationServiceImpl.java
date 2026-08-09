package com.prolink.application.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.prolink.application.client.RecruitmentClient;
import com.prolink.application.client.UserClient;
import com.prolink.application.dto.ApplyJobRequestDTO;
import com.prolink.application.dto.ApplyJobResponseDTO;
import com.prolink.application.dto.JobResponseDTO;
import com.prolink.application.dto.UserResponseDTO;
import com.prolink.application.entity.JobApplication;
import com.prolink.application.enums.ApplicationStatus;
import com.prolink.application.exception.ApplicationNotFoundException;
import com.prolink.application.exception.DuplicateApplicationException;
import com.prolink.application.repository.ApplicationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {
	
	private final ApplicationRepository applicationRepository;
	private final ModelMapper modelMapper;
	private final RecruitmentClient recruitmentClient;
	private final UserClient userClient;
	
	@Override
	public ApplyJobResponseDTO applyJob(ApplyJobRequestDTO request) {
		// TODO Auto-generated method stub
		if(applicationRepository.findByUserIdAndJobId(request.getUserId(), request.getJobId()).isPresent()) {
			throw new DuplicateApplicationException();
		}
				
		recruitmentClient.getJobById(request.getJobId());
		userClient.getUserById(request.getUserId());
		JobApplication application = JobApplication.builder()
		        .jobId(request.getJobId())
		        .userId(request.getUserId())
		        .resumeUrl(request.getResumeUrl())
		        .coverLetterUrl(request.getCoverLetterUrl())
		        .applicationStatus(ApplicationStatus.APPLIED)
		        .build();
		application = applicationRepository.save(application);
		ApplyJobResponseDTO response = modelMapper.map(application, ApplyJobResponseDTO.class);
		
		response.setMessage("Application submitted successfully.");
		return response;
	}

	// Helper method to convert entities into response DTOs
	private List<ApplyJobResponseDTO> mapApplications(List<JobApplication> applications){
		if(applications.isEmpty()) {
			throw new RuntimeException("No applications found");
		}
		return applications.stream()
				.map(application -> modelMapper.map(application, ApplyJobResponseDTO.class))
				.toList();
	}
	
	@Override
	public List<ApplyJobResponseDTO> getApplicationsByUser(Long userId) {
		return mapApplications(applicationRepository.findByUserId(userId));
	}

	@Override
	public List<ApplyJobResponseDTO> getApplicationsByJob(Long jobId) {
		return mapApplications(applicationRepository.findByJobId(jobId));
	}

	
	// Helper method to fetch application or throw exception
	private JobApplication findApplication(Long applicationId) {
		 return applicationRepository.findById(applicationId)
				 .orElseThrow(() -> new ApplicationNotFoundException(applicationId));
	}
	 
	@Override
	public ApplyJobResponseDTO getApplicationById(Long applicationId) {
		JobApplication application = findApplication(applicationId);
		return modelMapper.map(application, ApplyJobResponseDTO.class);
	}

	@Override
	public ApplyJobResponseDTO withdrawApplication(Long applicationId) {
		JobApplication application = findApplication(applicationId);
		if(application.getApplicationStatus() == ApplicationStatus.WITHDRAWN) {
			throw new RuntimeException("Applicationn already  withdrawn.");
		}
		application.setApplicationStatus(ApplicationStatus.WITHDRAWN);
		application = applicationRepository.save(application);
		return modelMapper.map(application, ApplyJobResponseDTO.class);
	}

	@Override
	public ApplyJobResponseDTO updateApplicationStatus(Long applicationId, ApplicationStatus status) {
		JobApplication application = findApplication(applicationId);
		if (application.getApplicationStatus() == status) {
		    throw new RuntimeException("Application already has this status.");
		}
		application.setApplicationStatus(status);
		application = applicationRepository.save(application);
		return modelMapper.map(application, ApplyJobResponseDTO.class);
	}
}
