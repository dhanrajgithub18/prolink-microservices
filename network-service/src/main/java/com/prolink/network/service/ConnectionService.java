package com.prolink.network.service;

import java.util.List;

import com.prolink.network.dto.ConnectionRequestDTO;
import com.prolink.network.dto.ConnectionResponseDTO;


public interface ConnectionService{
	ConnectionResponseDTO sendConnectionRequest(ConnectionRequestDTO request);
	
	List<ConnectionResponseDTO> getMyConnections(Long userId);
	
}
