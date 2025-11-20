package com.example.social_media.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.example.social_media.dto.SocialPostDTO;
import com.example.social_media.dto.SocialPostResponse;
import com.example.social_media.model.SocialPost;
import com.example.social_media.repository.SocialPostRepo;

public class SocialPostServiceImpl implements SocialPostService{

	

	@Autowired
	private SocialPostRepo socialPostRepo;
	
	@Autowired
	private ModelMapper modelMapper;
	@Override
	public SocialPostResponse getSocialPost(int pageNumber, int size) {
		// TODO Auto-generated method stub
		Pageable pageRequest = PageRequest.of(pageNumber, size);
		Page<SocialPost> posts = socialPostRepo.findAll(pageRequest);
		
		List<SocialPostDTO> convertedPost = posts.stream()
				.map(e-> modelMapper.map(e, SocialPostDTO.class))
				.toList();
		
		SocialPostResponse postResponse = new SocialPostResponse();
		
		postResponse.setContent(convertedPost);
		postResponse.setTotalElement(posts.getTotalElements());
		postResponse.setTotalPages(posts.getTotalPages());
		postResponse.setSize(posts.getSize());
		postResponse.setNumber(posts.getNumber());
		postResponse.setTotalNumberOfElement(posts.getNumberOfElements());
		postResponse.setLastPage(posts.isLast());
		
		return postResponse;
	
		
	}

	@Override
	public SocialPostDTO addSocialPost(SocialPostDTO socialPostDTO) {
		// TODO Auto-generated method stub
		
		SocialPost post = modelMapper.map(socialPostDTO, SocialPost.class);
		socialPostRepo.save(post);
		SocialPostDTO postResponseDTO = modelMapper.map(post, SocialPostDTO.class);
		return postResponseDTO;
	}
	

}
