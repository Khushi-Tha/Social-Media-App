package com.example.social_media.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.example.social_media.dto.SocialProfileDTO;
import com.example.social_media.dto.SocialProfileResponse;
import com.example.social_media.model.SocialProfile;
import com.example.social_media.repository.SocialProfileRepo;

public class SocialProfileServiceImpl implements SocialProfileService{

	@Autowired
	private SocialProfileRepo socialProfileRepo;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public SocialProfileResponse getSocialProfile(int pageNumber, int size) {
		// TODO Auto-generated method stub
		Pageable pageRequest = PageRequest.of(pageNumber, size);
		Page<SocialProfile> profile = socialProfileRepo.findAll(pageRequest);
		
		List<SocialProfileDTO> convertedProfile = profile.stream()
				.map(e-> modelMapper.map(e, SocialProfileDTO.class))
				.toList();
		
		SocialProfileResponse profileResponse = new SocialProfileResponse();
		
		profileResponse.setContent(convertedProfile);
		profileResponse.setTotalElement(profile.getTotalElements());
		profileResponse.setTotalPages(profile.getTotalPages());
		profileResponse.setSize(profile.getSize());
		profileResponse.setNumber(profile.getNumber());
		profileResponse.setTotalNumberOfElement(profile.getNumberOfElements());
		profileResponse.setLastPage(profile.isLast());
		
		return profileResponse;
	
		
	}

	@Override
	public SocialProfileDTO addSocialProfile(SocialProfileDTO socialProfileDTO) {
		// TODO Auto-generated method stub
		SocialProfile pro = modelMapper.map(socialProfileDTO, SocialProfile.class);
		socialProfileRepo.save(pro);
		SocialProfileDTO profileResponseDTO = modelMapper.map(pro, SocialProfileDTO.class);
		return profileResponseDTO;
	}



}
