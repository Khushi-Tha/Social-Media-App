package com.example.social_media.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.social_media.dto.SocialGroupDTO;
import com.example.social_media.dto.SocialProfileDTO;
import com.example.social_media.dto.SocialProfileResponse;
import com.example.social_media.service.SocialGroupService;
import com.example.social_media.service.SocialProfileService;

@RestController
@RequestMapping("/api/v1")
public class SocialProfileController {
	

	@Autowired
	private SocialProfileService socialProfileService;
	
	
	@GetMapping("/view-profile")
	ResponseEntity<SocialProfileResponse> getSocialProfile(
			@RequestParam(name ="pn" , defaultValue = "0") int pageNumber,
			@RequestParam(name = "s" , defaultValue = "10" ) int size
			){
		SocialProfileResponse viewProfile = socialProfileService.getSocialProfile(pageNumber , size);
		return ResponseEntity.ok().body(viewProfile);
	}
	
	
	@PostMapping("/add-profile")
	ResponseEntity<SocialProfileDTO> addSocialProfile(@RequestBody SocialProfileDTO socialProfileDTO){
		SocialProfileDTO addProfile = socialProfileService.addSocialProfile(socialProfileDTO);
		return ResponseEntity.accepted().body(addProfile);
	}

	 @DeleteMapping("/remove/{profileId}")
	  ResponseEntity<SocialProfileDTO> deleteProfile(@PathVariable Long profileId) {
        SocialProfileDTO deleted = socialProfileService.deleteProfile(profileId);
	     return ResponseEntity.ok(deleted);
	 }

	    
	 @PutMapping("/update/{profileId}")
	 ResponseEntity<SocialProfileDTO> updateProfile(
	            @PathVariable Long profileId,
	            @RequestBody SocialProfileDTO socialProfileDTO) {

	     SocialProfileDTO updated = socialProfileService.updateProfile(profileId, socialProfileDTO);
	     return ResponseEntity.ok(updated);
	 }

	
}
