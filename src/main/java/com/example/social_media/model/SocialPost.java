package com.example.social_media.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SocialPost {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long postId;
    private String postDesc;          // main post text or caption
    private int ratings;              // likes or rating count
    private String mediaUrl;          // image/video URL
    private String postType;          // e.g., "text", "image", "video"
    private LocalDateTime createdAt;  // when the post was created
    private LocalDateTime updatedAt;  // last modified timestamp
    private boolean isPublic;         // visibility flag
    private int commentsCount;        // number of comments
    private int sharesCount;          // number of times shared
    private String location;          // optional geo-location (e.g., "Delhi, India")

    
    @ManyToOne
    @JoinColumn(name = "SOCIAL_ID")   // better to keep consistent uppercase naming
    private SocialUser socialUser;
}
