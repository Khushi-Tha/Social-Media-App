package com.example.social_media.service;

import com.example.social_media.dto.SocialPostDTO;
import com.example.social_media.dto.SocialPostResponse;

public interface SocialPostService {

public SocialPostResponse getSocialPost(int pageNumber, int size);
	
	public SocialPostDTO addSocialPost(SocialPostDTO socialPostDTO);

	public SocialPostDTO deletePosts(Long postId);

	public SocialPostDTO updatePosts(Long postId, SocialPostDTO socialPostDTO);

}
