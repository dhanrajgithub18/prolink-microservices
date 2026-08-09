package com.prolink.application.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.prolink.application.enums.ApplicationStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;

@Entity
@Table(name = "job_application")
@Data
@Builder
public class JobApplication {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private Long jobId;
	
	@Column(nullable = false)
	private Long userId;
	
	@Column(nullable = false)
	private String resumeUrl;
	
	private String coverLetterUrl;
	
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private ApplicationStatus applicationStatus;

	@CreationTimestamp
	private LocalDateTime appliedAt;
	
	@UpdateTimestamp
	private LocalDateTime updatedAt;
}
