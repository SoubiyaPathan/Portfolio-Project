package com.portfolio.mapper;

import com.portfolio.dto.ExperienceDTO;
import com.portfolio.entity.Experience;
import com.portfolio.entity.PersonalInfo;

public class ExperienceMapper {

    public static ExperienceDTO toDTO(Experience entity) {

        if (entity == null) return null;

        ExperienceDTO dto = new ExperienceDTO();

        dto.setId(entity.getId());
        dto.setCompanyName(entity.getCompanyName());
        dto.setJobTitle(entity.getJobTitle());
        dto.setClientName(entity.getClientName());
        dto.setEmploymentType(entity.getEmploymentType());
        dto.setStartDate(entity.getStartDate());
        dto.setEndDate(entity.getEndDate());
        dto.setIsCurrent(entity.getIsCurrent());
        dto.setLocation(entity.getLocation());

        if (entity.getPersonalInfo() != null) {
            dto.setPersonalInfoId(entity.getPersonalInfo().getId());
        }

        return dto;
    }

    public static Experience toEntity(
            ExperienceDTO dto, PersonalInfo personalInfo) {

        if (dto == null) return null;

        Experience entity = new Experience();

        entity.setId(dto.getId());
        entity.setCompanyName(dto.getCompanyName());
        entity.setJobTitle(dto.getJobTitle());
        entity.setClientName(dto.getClientName());
        entity.setEmploymentType(dto.getEmploymentType());
        entity.setStartDate(dto.getStartDate());
        entity.setEndDate(dto.getEndDate());
        entity.setIsCurrent(dto.getIsCurrent());
        entity.setLocation(dto.getLocation());
        entity.setPersonalInfo(personalInfo);

        return entity;
    }
}
