package com.portfolio.mapper;

import com.portfolio.dto.ProfileHighlightsDTO;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.entity.ProfileHighlights;

public class ProfileHighlightsMapper {

    public static ProfileHighlightsDTO toDTO(ProfileHighlights entity) {

        if (entity == null) return null;

        ProfileHighlightsDTO dto = new ProfileHighlightsDTO();

        dto.setId(entity.getId());
        dto.setHighlightTitle(entity.getHighlightTitle());
        dto.setDescription(entity.getDescription());
        dto.setCategory(entity.getCategory());
        dto.setDisplayOrder(entity.getDisplayOrder());

        if (entity.getPersonalInfo() != null) {
            dto.setPersonalInfoId(entity.getPersonalInfo().getId());
        }

        return dto;
    }

    public static ProfileHighlights toEntity(
            ProfileHighlightsDTO dto, PersonalInfo personalInfo) {

        if (dto == null) return null;

        ProfileHighlights entity = new ProfileHighlights();

        entity.setId(dto.getId());
        entity.setHighlightTitle(dto.getHighlightTitle());
        entity.setDescription(dto.getDescription());
        entity.setCategory(dto.getCategory());
        entity.setDisplayOrder(dto.getDisplayOrder());
        entity.setPersonalInfo(personalInfo);

        return entity;
    }
}