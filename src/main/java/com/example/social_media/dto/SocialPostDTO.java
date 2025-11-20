package com.example.social_media.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SocialPostDTO {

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
    private String location;   
}
