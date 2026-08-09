package com.prolink.application.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.prolink.application.dto.JobResponseDTO;

@FeignClient(name = "recruitment-service")
public interface RecruitmentClient {
	@GetMapping("/api/jobs/{jobId}")
	JobResponseDTO getJobById(@PathVariable Long jobId);
}
