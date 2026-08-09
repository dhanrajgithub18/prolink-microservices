package com.prolink.application.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prolink.application.dto.ApplyJobRequestDTO;
import com.prolink.application.dto.ApplyJobResponseDTO;
import com.prolink.application.enums.ApplicationStatus;
import com.prolink.application.service.ApplicationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
	private final ApplicationService applicationService;
	
	public ApplicationController(ApplicationService applicationService){
		this.applicationService = applicationService;
	}
	
	@PostMapping
	public ResponseEntity<ApplyJobResponseDTO> applyJob(@Valid @RequestBody ApplyJobRequestDTO request){
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(applicationService.applyJob(request));
	}
	
	@GetMapping("user/{userId}")
	public ResponseEntity<List<ApplyJobResponseDTO>> getApplicationsByUser(@PathVariable Long userId){
		return ResponseEntity.ok(applicationService.getApplicationsByUser(userId));
	}
	
	@GetMapping("job/{jobId}")
	public ResponseEntity<List<ApplyJobResponseDTO>> getApplicationsByJob(@PathVariable Long jobId){
		return ResponseEntity.ok(applicationService.getApplicationsByJob(jobId));
	}
	
	@GetMapping("/{applicationId}")
	public ResponseEntity<ApplyJobResponseDTO> getApplicationById(@PathVariable Long applicationId){
		return ResponseEntity.ok(applicationService.getApplicationById(applicationId));
	}
	
	@PutMapping("/{applicationId}/withdraw")
	public ResponseEntity<ApplyJobResponseDTO>  withdrawApplication(@PathVariable Long applicationId){
		return ResponseEntity.ok(applicationService.withdrawApplication(applicationId));
	}
	
	@PutMapping("/{applicationId}/status/{status}")
	public ResponseEntity<ApplyJobResponseDTO>  updateApplicationStatus(@PathVariable Long applicationId,
																		@PathVariable ApplicationStatus status){
		return ResponseEntity.ok(applicationService.updateApplicationStatus(applicationId, status));
	}
}

