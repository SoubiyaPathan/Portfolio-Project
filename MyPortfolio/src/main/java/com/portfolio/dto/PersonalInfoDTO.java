package com.portfolio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonalInfoDTO {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String designation;
    private String careerObjective;
    private String profileImage;
    private String resumeUrl;
    private String location;
    private String linkedinUrl;
}