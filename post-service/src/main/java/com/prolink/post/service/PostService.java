package com.prolink.post.service;


import com.prolink.post.dto.CreatePostRequestDTO;
import com.prolink.post.dto.CreatePostResponseDTO;

public interface PostService {

	CreatePostResponseDTO createPost(CreatePostRequestDTO request);
	
	CreatePostResponseDTO editPost(Long postId, CreatePostRequestDTO request);
	
	void deletePost(Long postId);
	
}
