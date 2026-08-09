package com.prolink.network.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.prolink.network.dto.ConnectionRequestDTO;
import com.prolink.network.dto.ConnectionResponseDTO;
import com.prolink.network.entity.Connection;
import com.prolink.network.repository.ConnectionRepository;
import com.prolink.network.enums.ConnectionStatus;

@Service
public class ConnectionServiceImpl implements ConnectionService {

	private final ConnectionRepository connectionRepository;
	private final ModelMapper modelMapper;
	
	ConnectionServiceImpl(ConnectionRepository connectionRepository, ModelMapper modelMapper){
		this.connectionRepository = connectionRepository;
		this.modelMapper = modelMapper;
	}
	
	@Override
	public ConnectionResponseDTO sendConnectionRequest(ConnectionRequestDTO request) {
		if(request.getSenderId().equals(request.getReceiverId())) {
			throw new RuntimeException("You cannot send a connection request to yourself.");
		}
		
		connectionRepository.findBySenderIdAndReceiverId(request.getSenderId(), request.getReceiverId())
				.ifPresent(connection -> {throw new RuntimeException("Connection request already exists.");
				});
		
		Connection connection = new Connection();
		connection.setSenderId(request.getSenderId());
		connection.setReceiverId(request.getReceiverId());
		connection.setStatus(ConnectionStatus.PENDING);
		
		Connection savedConnection = connectionRepository.save(connection);
		
		ConnectionResponseDTO connectionResponseDTO = modelMapper.map(savedConnection, ConnectionResponseDTO.class);
		connectionResponseDTO.setMessage("Connection request has been sent!");
 		return connectionResponseDTO;
	}

	@Override
	public List<ConnectionResponseDTO> getMyConnections(Long userId) {
		// TODO Auto-generated method stub
		List<Connection> myConnections = connectionRepository.findAcceptedConnections(userId, ConnectionStatus.ACCEPTED);
		
		
		return myConnections.stream()
				.map(connection -> modelMapper.map(connection, ConnectionResponseDTO.class))
				.toList();
	}

}



























