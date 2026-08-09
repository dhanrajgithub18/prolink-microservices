package com.prolink.recruitment.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prolink.recruitment.entity.Job;
import com.prolink.recruitment.enums.ExperienceLevel;
import com.prolink.recruitment.enums.JobType;

@Repository
public interface JobRepository extends JpaRepository<Job, Long>{
	List<Job> findByJobTitle(String jobTitle); 
	
	List<Job> findByJobType(JobType jobType);
	
	List<Job> findByExperienceLevel(ExperienceLevel experienceLevel);
	
	List<Job> findByApplicationDeadline(LocalDateTime applicationDeadline);
	
	List<Job> findByLocation(String location);

	List<Job> findByIndustry(String industry);
}
    

