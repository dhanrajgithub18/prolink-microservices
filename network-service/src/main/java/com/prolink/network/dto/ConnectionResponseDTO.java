package com.prolink.network.dto;

import com.prolink.network.enums.ConnectionStatus;

import lombok.Data;

@Data
public class ConnectionResponseDTO {

	private Long id;
	
	private String message;
	
	private ConnectionStatus status;
}
