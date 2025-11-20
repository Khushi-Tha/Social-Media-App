package com.example.social_media.service;

import com.example.social_media.dto.SocialUserDTO;
import com.example.social_media.dto.SocialUserResponse;

public interface SocialUserService {

public SocialUserResponse getUser(int pageNumber, int size);
	
	public SocialUserDTO addUser(SocialUserDTO socialUserDTO);

	public SocialUserDTO removeUser(Long userId);

	public SocialUserDTO updateUser(Long userId, SocialUserDTO socialUserDTO);

}
