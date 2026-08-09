package com.prolink.network.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prolink.network.dto.ConnectionRequestDTO;
import com.prolink.network.dto.ConnectionResponseDTO;
import com.prolink.network.service.ConnectionService;

@RestController
@RequestMapping("/api/connections")
public class ConnectionController {
	
	private final ConnectionService connectionService; 
	
	ConnectionController(ConnectionService connectionService){
		this.connectionService = connectionService;
	}
	
	@PostMapping("/request")
	ResponseEntity<ConnectionResponseDTO> sendConnectionRequest(@RequestBody ConnectionRequestDTO request){
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(connectionService.sendConnectionRequest(request));
	}
	
	@GetMapping("/{userId}")
	ResponseEntity<List<ConnectionResponseDTO>> getMyConnections(@PathVariable Long userId){
		return ResponseEntity.ok(connectionService.getMyConnections(userId));
	}
}
