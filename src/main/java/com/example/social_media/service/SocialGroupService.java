package com.example.social_media.service;

import com.example.social_media.dto.SocialGroupDTO;
import com.example.social_media.dto.SocialGroupResponse;

public interface SocialGroupService {

	
public SocialGroupResponse getSocialGrp(int pageNumber, int size);
	
	public SocialGroupDTO addSocialGrp(SocialGroupDTO socialGroupDTO);

//	public static SocialGroupDTO getGroupById(Long id) {
//		// TODO Auto-generated method stub
//		return null;
//	}

	public SocialGroupDTO removeGrps(Long groupId);

	public SocialGroupDTO updateGrps(Long groupId, SocialGroupDTO socialGroupDTO);

}
