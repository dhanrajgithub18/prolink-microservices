package com.prolink.recruitment.service;



import java.time.LocalDateTime;
import java.util.List;

import com.prolink.recruitment.dto.CreateJobRequestDTO;
import com.prolink.recruitment.dto.CreateJobResponseDTO;
import com.prolink.recruitment.enums.ExperienceLevel;
import com.prolink.recruitment.enums.JobType;

public interface JobService {
	CreateJobResponseDTO createJob(CreateJobRequestDTO request);
	
	List<CreateJobResponseDTO> getAllJobs();
	
	CreateJobResponseDTO getJobById(Long jobId);
	
	List<CreateJobResponseDTO> getJobByLocation(String location);
	
	List<CreateJobResponseDTO> getJobByIndustry(String industry);
	
	List<CreateJobResponseDTO> getJobByJobTitle(String jobTitle);

	List<CreateJobResponseDTO> getJobByJobType(JobType jobType);

	List<CreateJobResponseDTO> getJobByExperienceLevel(ExperienceLevel experienceLevel);

	List<CreateJobResponseDTO> getJobByApplicationDeadline(LocalDateTime applicationDeadline);
}
