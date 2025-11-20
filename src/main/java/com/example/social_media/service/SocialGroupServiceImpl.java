package com.example.social_media.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.example.social_media.dto.SocialGroupDTO;
import com.example.social_media.dto.SocialGroupResponse;
import com.example.social_media.model.SocialGroup;
import com.example.social_media.repository.SocialGroupRepo;

public class SocialGroupServiceImpl implements SocialGroupService{
	
	

	@Autowired
	private SocialGroupRepo socialGroupRepo;
	
	@Autowired
	private ModelMapper modelMapper;


	@Override
	public SocialGroupResponse getSocialGrp(int pageNumber, int size) {
		// TODO Auto-generated method stub
		
		Pageable pageRequest = PageRequest.of(pageNumber, size);
		Page<SocialGroup> grp = socialGroupRepo.findAll(pageRequest);
		
		List<SocialGroupDTO> convertedGrp = grp.stream()
				.map(e-> modelMapper.map(e, SocialGroupDTO.class))
				.toList();
		
		SocialGroupResponse grpResponse = new SocialGroupResponse();
		
		grpResponse.setContent(convertedGrp);
		grpResponse.setTotalElement(grp.getTotalElements());
		grpResponse.setTotalPages(grp.getTotalPages());
		grpResponse.setSize(grp.getSize());
		grpResponse.setNumber(grp.getNumber());
		grpResponse.setTotalNumberOfElement(grp.getNumberOfElements());
		grpResponse.setLastPage(grp.isLast());
		
		return grpResponse;
	}
	
	@Override
	public SocialGroupDTO addSocialGrp(SocialGroupDTO socialGroupDTO) {
		// TODO Auto-generated method stub
		SocialGroup grps = modelMapper.map(socialGroupDTO, SocialGroup.class);
		socialGroupRepo.save(grps);
		SocialGroupDTO grpResponseDTO = modelMapper.map(grps, SocialGroupDTO.class);
		return grpResponseDTO;
	}

}
