package com.example.social_media.service;

import com.example.social_media.dto.SocialProfileDTO;
import com.example.social_media.dto.SocialProfileResponse;

public interface SocialProfileService {

    public SocialProfileResponse getSocialProfile(int pageNumber, int size);
	
	public SocialProfileDTO addSocialProfile(SocialProfileDTO socialProfileDTO);

	public SocialProfileDTO deleteProfile(Long profileId);

	public SocialProfileDTO updateProfile(Long profileId, SocialProfileDTO socialProfileDTO);


}
