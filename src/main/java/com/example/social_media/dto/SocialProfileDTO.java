package com.example.social_media.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SocialProfileDTO {

	private Long profileId;
    private String desc;               // short description / about
    private String occupation;         // job or profession
    private String education;          // educational background
    private String websiteUrl;         // personal or professional website
    private String interests;          // user interests (comma-separated)
    private String profileBannerUrl;   // cover photo/banner URL
    private String relationshipStatus; // single, married, etc.
    private String hometown;           // hometown or origin
    private LocalDate birthDate;       // date of birth
    private String language;     
}
