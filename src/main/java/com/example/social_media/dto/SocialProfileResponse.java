package com.example.social_media.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SocialProfileResponse {

	private List<SocialProfileDTO> content;
	private Long totalElement; 
	private int totalPages;
	private int size;
	private int number;
	private int totalNumberOfElement;
	private boolean isLastPage;
}
