package com.prolink.recruitment.dto;

import java.time.LocalDateTime;

import com.prolink.recruitment.enums.ExperienceLevel;
import com.prolink.recruitment.enums.JobType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateJobResponseDTO {
	
	private Long id;

    private String jobTitle;

    private String companyName;

    private String location;

    private String description;

    private String qualification;

    private ExperienceLevel experienceLevel;

    private JobType jobType;

    private LocalDateTime applicationDeadline;

    private LocalDateTime postedAt;

    private String industry;

    private String message;
}
