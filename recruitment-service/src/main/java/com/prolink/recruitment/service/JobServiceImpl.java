package com.prolink.recruitment.service;

import java.time.LocalDateTime;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.prolink.recruitment.dto.CreateJobRequestDTO;
import com.prolink.recruitment.dto.CreateJobResponseDTO;
import com.prolink.recruitment.entity.Job;
import com.prolink.recruitment.enums.ExperienceLevel;
import com.prolink.recruitment.enums.JobType;
import com.prolink.recruitment.repository.JobRepository;

@Service
public class JobServiceImpl implements JobService{
	private final JobRepository jobRepository;
	private final ModelMapper modelMapper;
	
	public JobServiceImpl(JobRepository jobRepository, ModelMapper modelMapper) {
		this.jobRepository = jobRepository;
		this.modelMapper = modelMapper;
	}

	@Override
	public CreateJobResponseDTO createJob(CreateJobRequestDTO request) {
		Job job = Job.builder()
				.jobTitle(request.getJobTitle())
				.companyName(request.getCompanyName())
				.location(request.getLocation())
				.description(request.getDescription())
				.qualification(request.getQualification())
				.experienceLevel(request.getExperienceLevel())
				.applicationDeadline(request.getApplicationDeadline())
				.industry(request.getIndustry())
				.postedAt(LocalDateTime.now())
				.jobType(request.getJobType())
				.build();
		Job savedJob = jobRepository.save(job);
		CreateJobResponseDTO response = modelMapper.map(savedJob, CreateJobResponseDTO.class);
		response.setMessage("Job created successfully!");
		return response;
	}

	@Override
	public List<CreateJobResponseDTO> getAllJobs() {
		// TODO Auto-generated method stub
		List<Job> jobs = jobRepository.findAll();
		
		return jobs.stream()
				.map(job -> modelMapper.map(job, CreateJobResponseDTO.class))
				.toList();
	}

	@Override
	public CreateJobResponseDTO getJobById(Long jobId) {
		// TODO Auto-generated method stub
		Job job = jobRepository.findById(jobId)
				.orElseThrow(()-> new RuntimeException("No job found for this id!"));
		
		return modelMapper.map(job, CreateJobResponseDTO.class);
	}

	@Override
	public List<CreateJobResponseDTO> getJobByLocation(String location) {
		// TODO Auto-generated method stub
		List<Job> jobs = jobRepository.findByLocation(location);
		if(jobs.isEmpty()) {
			throw new RuntimeException("No jobs found for this " + location + " Location");
		}
		return jobs.stream().map(job -> modelMapper.map(job, CreateJobResponseDTO.class)).toList();
	}

	@Override
	public List<CreateJobResponseDTO> getJobByIndustry(String industry) {
		// TODO Auto-generated method stub
		List<Job> jobs = jobRepository.findByIndustry(industry);
		if(jobs.isEmpty()) {
			throw new RuntimeException("No job found for this " + industry + " Industry");
		}
		return jobs.stream().map(job -> modelMapper.map(job, CreateJobResponseDTO.class)).toList();
	}

	@Override
	public List<CreateJobResponseDTO> getJobByJobTitle(String jobTitle) {
		// TODO Auto-generated method stub
		List<Job> jobs = jobRepository.findByJobTitle(jobTitle);
		if(jobs.isEmpty()) {
			throw new RuntimeException("No jobs found with job title: " + jobTitle);
		}
		return jobs.stream().map(job -> modelMapper.map(job, CreateJobResponseDTO.class)).toList();
	}

	@Override
	public List<CreateJobResponseDTO> getJobByJobType(JobType jobType) {
		// TODO Auto-generated method stub
		List<Job> jobs = jobRepository.findByJobType(jobType);
		if(jobs.isEmpty()) {
			throw new RuntimeException("No jobs found for job type: " + jobType);
		}
		return jobs.stream().map(job -> modelMapper.map(job, CreateJobResponseDTO.class)).toList();
	}

	@Override
	public List<CreateJobResponseDTO> getJobByExperienceLevel(ExperienceLevel experienceLevel) {
		// TODO Auto-generated method stub
		List<Job> jobs = jobRepository.findByExperienceLevel(experienceLevel);
		if(jobs.isEmpty()) {
			throw new RuntimeException("No jobs found for experience level: " + experienceLevel);
		}
		return jobs.stream().map(job -> modelMapper.map(job, CreateJobResponseDTO.class)).toList();
	}

	@Override
	public List<CreateJobResponseDTO> getJobByApplicationDeadline(LocalDateTime applicationDeadline) {
		// TODO Auto-generated method stub
		List<Job> jobs = jobRepository.findByApplicationDeadline(applicationDeadline);
		if(jobs.isEmpty()) {
			throw new RuntimeException("No jobs found with application deadline: " + applicationDeadline);
		}
		return jobs.stream().map(job -> modelMapper.map(job, CreateJobResponseDTO.class)).toList();
	}

}
