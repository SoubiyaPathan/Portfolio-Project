package com.portfolio.mapper;

import com.portfolio.dto.EducationDTO;
import com.portfolio.entity.Education;
import com.portfolio.entity.PersonalInfo;

public class EducationMapper {

    public static EducationDTO toDTO(Education entity) {

        if (entity == null) return null;

        EducationDTO dto = new EducationDTO();

        dto.setId(entity.getId());
        dto.setInstitutionName(entity.getInstitutionName());
        dto.setQualification(entity.getQualification());
        dto.setSpecialization(entity.getSpecialization());
        dto.setStartYear(entity.getStartYear());
        dto.setEndYear(entity.getEndYear());
        dto.setLocation(entity.getLocation());
        dto.setScore(entity.getScore());
        dto.setScoreType(entity.getScoreType());

        if (entity.getPersonalInfo() != null) {
            dto.setPersonalInfoId(entity.getPersonalInfo().getId());
        }

        return dto;
    }

    public static Education toEntity(EducationDTO educationDTO, PersonalInfo personalInfo){

        if(educationDTO == null){
            return null;
        }

        Education educationEntity = new Education();
        educationEntity.setId(educationDTO.getId());
        educationEntity.setInstitutionName(educationDTO.getInstitutionName());
        educationEntity.setQualification(educationDTO.getQualification());
        educationEntity.setSpecialization(educationDTO.getSpecialization());
        educationEntity.setStartYear(educationDTO.getStartYear());
        educationEntity.setEndYear(educationDTO.getEndYear());
        educationEntity.setLocation(educationDTO.getLocation());
        educationEntity.setScore(educationDTO.getScore());
        educationEntity.setScoreType(educationDTO.getScoreType());
        educationEntity.setPersonalInfo(personalInfo);

        return educationEntity;

    }
}
