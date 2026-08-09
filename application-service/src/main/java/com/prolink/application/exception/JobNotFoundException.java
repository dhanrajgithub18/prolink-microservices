package com.prolink.application.exception;

public class JobNotFoundException extends RuntimeException{
	public JobNotFoundException(Long jobId) {
        super("Job not found with ID: " + jobId);
    }
}	
