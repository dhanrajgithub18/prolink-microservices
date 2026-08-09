package com.prolink.network.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.prolink.network.entity.Connection;
import com.prolink.network.enums.ConnectionStatus;

@Repository
public interface ConnectionRepository extends JpaRepository<Connection, Long>{
	
	Optional<Connection> findBySenderIdAndReceiverId(Long senderId, Long receiverId);
	
	@Query("""
			SELECT c from Connection c 
			WHERE (c.senderId = :userId OR c.receiverId = :userId)
			AND c.status = :status
			""")
	List<Connection> findAcceptedConnections(Long userId, ConnectionStatus status);
}
 