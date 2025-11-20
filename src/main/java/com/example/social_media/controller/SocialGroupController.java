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
import com.example.social_media.dto.SocialGroupResponse;
import com.example.social_media.service.SocialGroupService;

@RestController
@RequestMapping("/api/v1")
public class SocialGroupController {

	@Autowired
	private SocialGroupService socialGrpService;
	
	
	@GetMapping("/view-grp")
	ResponseEntity<SocialGroupResponse> getSocialGrp(
			@RequestParam(name ="pn" , defaultValue = "0") int pageNumber,
			@RequestParam(name = "s" , defaultValue = "10" ) int size
			){
		SocialGroupResponse viewSocialGrp = socialGrpService.getSocialGrp(pageNumber , size);
		return ResponseEntity.ok().body(viewSocialGrp);
	}
	
	
	@PostMapping("/add-grp")
	ResponseEntity<SocialGroupDTO> addSocialGrp(@RequestBody SocialGroupDTO socialGroupDTO){
		SocialGroupDTO addGroup = socialGrpService.addSocialGrp(socialGroupDTO);
		return ResponseEntity.accepted().body(addGroup);
	}
	
	@DeleteMapping("/remove/{groupId}")
	ResponseEntity<SocialGroupDTO> deleteGrp(@PathVariable Long groupId){
		SocialGroupDTO delete = socialGrpService.removeGrps(groupId);
		return ResponseEntity.ok().body(delete);
	}
	
	
	@PutMapping("/update/{groupId}")
	ResponseEntity<SocialGroupDTO> updateGrp(
			@PathVariable Long groupId,
			@RequestBody SocialGroupDTO socialGroupDTO
			){
		SocialGroupDTO update = socialGrpService.updateGrps(groupId, socialGroupDTO);
		return ResponseEntity.ok().body(update);
	}
	
	
}
