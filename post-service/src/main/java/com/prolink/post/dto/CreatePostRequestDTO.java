package com.prolink.post.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreatePostRequestDTO {
	
	@NotNull(message = "User Id is required")
	private Long userId;
	
	@NotBlank(message = "Post content is required")
	private String content;
	
	private LocalDateTime scheduledAt;

}
