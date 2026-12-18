package com.portfolio.mapper;

import com.portfolio.dto.TechnicalSkillDTO;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.entity.TechnicalSkills;

public class TechnicalSkillsMapper {

    public static TechnicalSkillDTO toDTO(TechnicalSkills entity) {

        if (entity == null) return null;

        TechnicalSkillDTO dto = new TechnicalSkillDTO();

        dto.setId(entity.getId());
        dto.setSkillName(entity.getSkillName());
        dto.setCategory(entity.getCategory());
        dto.setProficiency(entity.getProficiency());
        dto.setDisplayOrder(entity.getDisplayOrder());

        if (entity.getPersonalInfo() != null) {
            dto.setPersonalInfoId(entity.getPersonalInfo().getId());
        }

        return dto;
    }

    public static TechnicalSkills toEntity(TechnicalSkillDTO dto, PersonalInfo personalInfo) {

        if (dto == null) return null;

        TechnicalSkills entity = new TechnicalSkills();

        entity.setId(dto.getId());
        entity.setSkillName(dto.getSkillName());
        entity.setCategory(dto.getCategory());
        entity.setProficiency(dto.getProficiency());
        entity.setDisplayOrder(dto.getDisplayOrder());
        entity.setPersonalInfo(personalInfo);

        return entity;
    }

}
