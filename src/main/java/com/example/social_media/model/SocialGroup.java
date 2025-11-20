package com.example.social_media.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SocialGroup {
	
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY )
	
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
    private boolean isActive;            // Whether the group is active

    @ManyToMany
	private List<SocialUser> users;
}
