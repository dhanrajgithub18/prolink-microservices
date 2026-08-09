package com.prolink.application.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prolink.application.entity.JobApplication;

@Repository
public interface ApplicationRepository extends JpaRepository<JobApplication,Long>{
	
	List<JobApplication> findByUserId(Long userId);
	
	List<JobApplication> findByJobId(Long jobId);
	
	Optional<JobApplication> findByUserIdAndJobId(Long userId, Long jobId);
}
