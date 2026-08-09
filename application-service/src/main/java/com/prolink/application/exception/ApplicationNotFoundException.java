package com.prolink.application.exception;

public class ApplicationNotFoundException extends RuntimeException {
	public ApplicationNotFoundException(Long applicationId) {
        super("Application not found with ID: " + applicationId);
    }
}
