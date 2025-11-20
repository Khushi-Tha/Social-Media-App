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

import com.example.social_media.dto.SocialUserDTO;
import com.example.social_media.dto.SocialUserResponse;
import com.example.social_media.service.SocialUserService;

@RestController
@RequestMapping("/api/v1")
public class SocialUserController {
	
	@Autowired
	private SocialUserService socialUserService;
	
	
	@GetMapping("/view-user")
	ResponseEntity<SocialUserResponse> getUser(
			@RequestParam(name ="pn" , defaultValue = "0") int pageNumber,
			@RequestParam(name = "s" , defaultValue = "10" ) int size
			){
		SocialUserResponse viewUser = socialUserService.getUser(pageNumber , size);
		return ResponseEntity.ok().body(viewUser);
	}
	
	
	@PostMapping("/add-admin")
	ResponseEntity<SocialUserDTO> addUser(@RequestBody SocialUserDTO socialUserDTO){
		SocialUserDTO addUs = socialUserService.addUser(socialUserDTO);
		return ResponseEntity.accepted().body(addUs);
	}
	
	@DeleteMapping("/remove/{userId}")
    public ResponseEntity<SocialUserDTO> deleteUser(@PathVariable Long userId) {
        SocialUserDTO deleted = socialUserService.removeUser(userId);
        return ResponseEntity.ok(deleted);
    }
	
	
	 @PutMapping("/update/{userId}")
	    public ResponseEntity<SocialUserDTO> updateUser(
	            @PathVariable Long userId,
	            @RequestBody SocialUserDTO socialUserDTO) {

	        SocialUserDTO updated = socialUserService.updateUser(userId, socialUserDTO);
	        return ResponseEntity.ok(updated);
	 }


}
