package com.prolink.post.dto;

import java.time.LocalDateTime;

import com.prolink.post.entity.PostStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePostResponseDTO {

	private Long Id;

    private String message;

    private LocalDateTime createdAt;

    private LocalDateTime scheduledAt;

    private PostStatus status;
    
}
