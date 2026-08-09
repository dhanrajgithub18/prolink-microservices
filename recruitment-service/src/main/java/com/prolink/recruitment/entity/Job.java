package com.prolink.recruitment.entity;

import java.time.LocalDateTime;

import com.prolink.recruitment.enums.ExperienceLevel;
import com.prolink.recruitment.enums.JobType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@Table(name = "jobs")
@AllArgsConstructor
@NoArgsConstructor
public class Job {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String jobTitle;
	
	private String companyName;
	
	private String location;
	
	private String description;
	
	private String qualification;
	
	@Enumerated(EnumType.STRING)
	private ExperienceLevel experienceLevel;
	
	@Enumerated(EnumType.STRING)
	private JobType jobType;
	
	private LocalDateTime applicationDeadline;
	
	private LocalDateTime postedAt;
	
	private String industry;
}
