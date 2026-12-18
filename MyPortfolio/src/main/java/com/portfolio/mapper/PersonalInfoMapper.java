package com.portfolio.mapper;

import com.portfolio.dto.PersonalInfoDTO;
import com.portfolio.entity.PersonalInfo;

public class PersonalInfoMapper {

    //convert Entity to DTO
    public static PersonalInfoDTO toDTO(PersonalInfo personalInfo){

        if(personalInfo == null){
            return null;
        }

        PersonalInfoDTO dto = new PersonalInfoDTO();

        dto.setId(personalInfo.getId());
        dto.setFullName(personalInfo.getFullName());
        dto.setEmail(personalInfo.getEmail());
        dto.setPhone(personalInfo.getPhone());
        dto.setDesignation(personalInfo.getDesignation());
        dto.setCareerObjective(personalInfo.getCareerObjective());
        dto.setProfileImage(personalInfo.getProfileImage());
        dto.setResumeUrl(personalInfo.getResumeUrl());
        dto.setLocation(personalInfo.getLocation());
        dto.setLinkedinUrl(personalInfo.getLinkedinUrl());

        return dto;
    }

    public static PersonalInfo toEntity(PersonalInfoDTO dto){

        if(dto == null){
            return null;
        }

        PersonalInfo personalInfo = new PersonalInfo();

        personalInfo.setId(dto.getId());
        personalInfo.setFullName(dto.getFullName());
        personalInfo.setEmail(dto.getEmail());
        personalInfo.setPhone(dto.getPhone());
        personalInfo.setDesignation(dto.getDesignation());
        personalInfo.setCareerObjective(dto.getCareerObjective());
        personalInfo.setProfileImage(dto.getProfileImage());
        personalInfo.setResumeUrl(dto.getResumeUrl());
        personalInfo.setLocation(dto.getLocation());
        personalInfo.setLinkedinUrl(dto.getLinkedinUrl());

        return personalInfo;
    }
}
