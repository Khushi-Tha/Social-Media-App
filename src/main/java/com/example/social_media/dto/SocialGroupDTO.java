package com.example.social_media.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class SocialGroupDTO {

	private Long groupId;
	private String groupName; 
	private String groupDescription; 
	private String category;            // e.g., "Tech", "Music", "Sports"
    private String privacyLevel;        // e.g., "Public", "Private"
    private LocalDateTime createdAt;    // When the group was created
    private String createdBy;           // Name or ID of the creator
    private int memberCount;            // Number of members
    private String groupIconUrl;        // URL for group’s profile picture
    private String groupBannerUrl;      // Optional cover/banner image
    private boolean isActive;     

}
