package com.prolink.application.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.prolink.application.dto.UserResponseDTO;

@FeignClient(name = "user-service")
public interface  UserClient {
	@GetMapping("/api/users/{userId}")
	UserResponseDTO getUserById(@PathVariable Long userId);
}
