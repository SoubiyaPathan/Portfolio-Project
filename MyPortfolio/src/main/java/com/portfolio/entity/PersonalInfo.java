package com.portfolio.entity;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "personal_info")
@JsonPropertyOrder({
        "id",
        "fullName",
        "email",
        "phone",
        "designation",
        "careerObjective",
        "profileImage",
        "resumeUrl",
        "location",
        "linkedinUrl"
})
public class PersonalInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name")
    private String fullName;

    private String email;

    private String phone;

    private String designation;

    @Column(name = "career_objective")
    private String careerObjective;

    @Column(name = "profile_image")
    private String profileImage;

    @Column(name = "resume_url")
    private String resumeUrl;

    private String location;

    @Column(name = "linkedin_url")
    private String linkedinUrl;


}
