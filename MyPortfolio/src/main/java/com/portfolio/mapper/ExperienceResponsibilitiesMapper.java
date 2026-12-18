package com.portfolio.mapper;

import com.portfolio.dto.ExperienceResponsibilitiesDTO;
import com.portfolio.entity.Experience;
import com.portfolio.entity.ExperienceResponsibility;

public class ExperienceResponsibilitiesMapper {

    public static ExperienceResponsibilitiesDTO toDTO(
            ExperienceResponsibility entity) {

        if (entity == null) return null;

        ExperienceResponsibilitiesDTO dto =
                new ExperienceResponsibilitiesDTO();

        dto.setId(entity.getId());
        dto.setResponsibility(entity.getResponsibility());
        dto.setDisplayOrder(entity.getDisplayOrder());

        if (entity.getExperience() != null) {
            dto.setExperienceId(entity.getExperience().getId());
        }

        return dto;
    }

    public static ExperienceResponsibility toEntity(
            ExperienceResponsibilitiesDTO dto, Experience experience) {

        if (dto == null) return null;

        ExperienceResponsibility entity =
                new ExperienceResponsibility();

        entity.setId(dto.getId());
        entity.setResponsibility(dto.getResponsibility());
        entity.setDisplayOrder(dto.getDisplayOrder());
        entity.setExperience(experience);

        return entity;
    }
}