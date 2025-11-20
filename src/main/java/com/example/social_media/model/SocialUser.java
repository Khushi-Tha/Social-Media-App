package com.example.social_media.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SocialUser {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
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
    private String language;           // preferred language

    
    
    @OneToOne(mappedBy = "socialProfile")
    private SocialUser socialUser;

}
