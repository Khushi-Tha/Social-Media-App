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

import com.example.social_media.dto.SocialPostDTO;
import com.example.social_media.dto.SocialPostResponse;
import com.example.social_media.service.SocialPostService;

@RestController
@RequestMapping("/api/v1")
public class SocialPostController {

	@Autowired
	private SocialPostService socialPostService;
	
	@GetMapping("/view-post")
	ResponseEntity<SocialPostResponse> getSocialPost(
			@RequestParam(name ="pn" , defaultValue = "0") int pageNumber,
			@RequestParam(name = "s" , defaultValue = "10" ) int size
			){
		SocialPostResponse viewPost = socialPostService.getSocialPost(pageNumber , size);
		return ResponseEntity.ok().body(viewPost);
	}
	
	
	@PostMapping("/add-post")
	ResponseEntity<SocialPostDTO> addSocialPost(@RequestBody SocialPostDTO socialPostDTO){
		SocialPostDTO addPost = socialPostService.addSocialPost(socialPostDTO);
		return ResponseEntity.accepted().body(addPost);
	}
	@DeleteMapping("/remove/{postId}")
	ResponseEntity<SocialPostDTO> deleteSocialPost(@PathVariable Long postId){
		SocialPostDTO delete = socialPostService.deletePosts(postId);
		return ResponseEntity.ok().body(delete);
	}
	
	
	@PutMapping("/update/{postId}")
	ResponseEntity<SocialPostDTO> updateSocialPost(
			@PathVariable Long postId,
			@RequestBody SocialPostDTO socialPostDTO
			){
		SocialPostDTO update = socialPostService.updatePosts(postId, socialPostDTO);
		return ResponseEntity.ok().body(update);
	}
	
	
}
