package com.prolink.post.service;

import java.time.LocalDateTime;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.prolink.post.dto.CreatePostRequestDTO;
import com.prolink.post.dto.CreatePostResponseDTO;
import com.prolink.post.entity.Post;
import com.prolink.post.entity.PostStatus;
import com.prolink.post.repository.PostRepository;

@Service
public class PostServiceImpl implements PostService {

	private final PostRepository postRepository;

	private final ModelMapper modelMapper;

	public PostServiceImpl(PostRepository postRepository, ModelMapper modelMapper) {
		this.modelMapper = modelMapper;
		this.postRepository = postRepository;
	}

	@Override
	public CreatePostResponseDTO createPost(CreatePostRequestDTO request) {
		Post post = modelMapper.map(request, Post.class);
		post.setCreatedAt(LocalDateTime.now());
//		if(post.getScheduledAt() == null) {
//			post.setStatus(PostStatus.PUBLISHED);
//		}else {
//			post.setStatus(PostStatus.SCHEDULED);
//		}
		post.setStatus(post.getScheduledAt() == null ? PostStatus.PUBLISHED : PostStatus.SCHEDULED);
		Post savedPost = postRepository.save(post);
		CreatePostResponseDTO createPostResponseDTO = modelMapper.map(savedPost, CreatePostResponseDTO.class);
		createPostResponseDTO.setMessage("Post created successfully");
		return createPostResponseDTO;
	}

	@Override
	public CreatePostResponseDTO editPost(Long postId, CreatePostRequestDTO request) {
		Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("No post availavble"));
		post.setContent(request.getContent());
		post.setScheduledAt(request.getScheduledAt());
		post.setStatus(post.getScheduledAt() == null ? PostStatus.PUBLISHED : PostStatus.SCHEDULED);
//		if (post.getScheduledAt() == null) {
//			post.setStatus(PostStatus.PUBLISHED);
//		} else {
//			post.setStatus(PostStatus.SCHEDULED);
//		}
		Post savedPost = postRepository.save(post);
		CreatePostResponseDTO createPostResponseDTO = modelMapper.map(savedPost, CreatePostResponseDTO.class);
		createPostResponseDTO.setMessage("Post updated successfully");
		return createPostResponseDTO;
	}

	@Override
	public void deletePost(Long postId) {
		Post post = postRepository.findById(postId)
				.orElseThrow(() -> new RuntimeException("No post found with id: " + postId));
		
		postRepository.deleteById(postId);
	}

}
