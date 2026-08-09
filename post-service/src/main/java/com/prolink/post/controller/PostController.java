package com.prolink.post.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prolink.post.dto.CreatePostRequestDTO;
import com.prolink.post.dto.CreatePostResponseDTO;
import com.prolink.post.service.PostService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/posts")
public class PostController {
	private final PostService postService;
	
	public PostController(PostService postService) {
		this.postService = postService;
	}
	
	@PostMapping
	public ResponseEntity<CreatePostResponseDTO> createPost(@Valid @RequestBody CreatePostRequestDTO request){
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(postService.createPost(request));
	}
	
	@PutMapping("/{postId}")
	public ResponseEntity<CreatePostResponseDTO> editPost(@PathVariable Long postId, @Valid @RequestBody CreatePostRequestDTO request){
		return ResponseEntity.ok(postService.editPost(postId, request));
	}
	
	@DeleteMapping("/{postId}")
	public ResponseEntity<Void> deletePost(@PathVariable Long postId){
		postService.deletePost(postId);
		return ResponseEntity.noContent().build();
	}
} 
