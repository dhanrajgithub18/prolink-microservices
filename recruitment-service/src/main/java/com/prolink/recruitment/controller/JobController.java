package com.prolink.recruitment.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prolink.recruitment.dto.CreateJobRequestDTO;
import com.prolink.recruitment.dto.CreateJobResponseDTO;
import com.prolink.recruitment.enums.ExperienceLevel;
import com.prolink.recruitment.enums.JobType;
import com.prolink.recruitment.service.JobService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {
	
	private final JobService jobService;
	
	@PostMapping
	public ResponseEntity<CreateJobResponseDTO> createJob(@Valid @RequestBody CreateJobRequestDTO request){
		return ResponseEntity.status(HttpStatus.CREATED).body(jobService.createJob(request));
	}
	
	@GetMapping
	public ResponseEntity<List<CreateJobResponseDTO>> getAllJobs(){
		System.out.println(">>> GET /api/jobs HIT");

	    List<CreateJobResponseDTO> jobs = jobService.getAllJobs();

	    System.out.println(">>> JOBS FETCHED: " + jobs.size());
		return ResponseEntity.ok(jobService.getAllJobs());
	}
	
	@GetMapping("/{jobId}")
	public ResponseEntity<CreateJobResponseDTO> getJobById(@PathVariable Long jobId){
		return ResponseEntity.ok(jobService.getJobById(jobId));
	}
	
	@GetMapping("/location/{location}")
	public ResponseEntity<List<CreateJobResponseDTO>> getJobByLocation(@PathVariable String location){
		return ResponseEntity.ok(jobService.getJobByLocation(location));
	}
	
	@GetMapping("/industry/{industry}")
	public ResponseEntity<List<CreateJobResponseDTO>> getJobByIndustry(@PathVariable String industry){
		return ResponseEntity.ok(jobService.getJobByIndustry(industry));
	}
	 
	@GetMapping("/title/{title}")
	public ResponseEntity<List<CreateJobResponseDTO>> getJobByJobTitle(@PathVariable String title){
		return ResponseEntity.ok(jobService.getJobByJobTitle(title));
	}

	@GetMapping("/type/{type}")
	public ResponseEntity<List<CreateJobResponseDTO>> getJobByJobType(@PathVariable JobType type){
		return ResponseEntity.ok(jobService.getJobByJobType(type));
	}

	@GetMapping("/experience/{experience}")
	public ResponseEntity<List<CreateJobResponseDTO>> getJobByExperienceLevel(@PathVariable ExperienceLevel experience){
		return ResponseEntity.ok(jobService.getJobByExperienceLevel(experience));
	}

	@GetMapping("/deadline/{deadline}")
	public ResponseEntity<List<CreateJobResponseDTO>> getJobByApplicationDeadline(@PathVariable  
			@DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime deadline){
		return ResponseEntity.ok(jobService.getJobByApplicationDeadline(deadline));
	}
}
