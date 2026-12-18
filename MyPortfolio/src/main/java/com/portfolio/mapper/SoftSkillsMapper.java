package com.portfolio.mapper;

import com.portfolio.dto.SoftSkillsDTO;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.entity.SoftSkills;

public class SoftSkillsMapper {

    public static SoftSkillsDTO toDTO(SoftSkills entity) {

        if (entity == null) return null;

        SoftSkillsDTO dto = new SoftSkillsDTO();

        dto.setId(entity.getId());
        dto.setSkillName(entity.getSkillName());
        dto.setDescription(entity.getDescription());

        if (entity.getPersonalInfo() != null) {
            dto.setPersonalInfoId(entity.getPersonalInfo().getId());
        }

        return dto;
    }

    public static SoftSkills toEntity(
            SoftSkillsDTO dto, PersonalInfo personalInfo) {

        if (dto == null) return null;

        SoftSkills entity = new SoftSkills();

        entity.setId(dto.getId());
        entity.setSkillName(dto.getSkillName());
        entity.setDescription(dto.getDescription());
        entity.setPersonalInfo(personalInfo);

        return entity;
    }
}
