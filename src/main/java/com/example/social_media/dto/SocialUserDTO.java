package com.example.social_media.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SocialUserDTO {

	
	private Long userId;
    private String userName;
    private int age;
    private String email;
    private String password;
    private String gender;
    private String location;
    private String bio;
    private String profilePictureUrl;
    private boolean isVerified;
    private String phoneNumber;
    private LocalDate joinedDate;
    private String status;
}
