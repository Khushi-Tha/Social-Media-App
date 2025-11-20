package com.example.social_media.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.example.social_media.model.SocialUser;
import com.example.social_media.dto.SocialUserDTO;
import com.example.social_media.dto.SocialUserResponse;
import com.example.social_media.repository.SocialUserRepo;

public class SocialUserServiceImpl implements SocialUserService {

	@Autowired
	private SocialUserRepo socialUserRepo;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public SocialUserResponse getUser(int pageNumber, int size) {
		// TODO Auto-generated method stub
		Pageable pageRequest = PageRequest.of(pageNumber, size);
		Page<SocialUser> users = socialUserRepo.findAll(pageRequest);
		
		List<SocialUserDTO> convertedUser = users.stream()
				.map(e-> modelMapper.map(e, SocialUserDTO.class))
				.toList();
		
		SocialUserResponse userResponse = new SocialUserResponse();
		
		userResponse.setContent(convertedUser);
		userResponse.setTotalElement(users.getTotalElements());
		userResponse.setTotalPages(users.getTotalPages());
		userResponse.setSize(users.getSize());
		userResponse.setNumber(users.getNumber());
		userResponse.setTotalNumberOfElement(users.getNumberOfElements());
		userResponse.setLastPage(users.isLast());
		
		return userResponse;
	
	}

	@Override
	public SocialUserDTO addUser(SocialUserDTO socialUserDTO) {
		// TODO Auto-generated method stub
		SocialUser user = modelMapper.map(socialUserDTO, SocialUser.class);
		socialUserRepo.save(user);
		SocialUserDTO userResponseDTO = modelMapper.map(user, SocialUserDTO.class);
		return userResponseDTO;
		
	}

}
