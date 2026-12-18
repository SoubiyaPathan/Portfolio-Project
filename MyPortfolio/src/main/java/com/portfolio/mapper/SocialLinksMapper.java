package com.portfolio.mapper;

import com.portfolio.dto.SocialLinksDTO;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.entity.SocialLinks;

public class SocialLinksMapper {

    public static SocialLinksDTO toDTO(SocialLinks entity) {

        if (entity == null) return null;

        SocialLinksDTO dto = new SocialLinksDTO();

        dto.setId(entity.getId());
        dto.setPlatformName(entity.getPlatformName());
        dto.setProfileUrl(entity.getProfileUrl());
        dto.setDisplayOrder(entity.getDisplayOrder());

        if (entity.getPersonalInfo() != null) {
            dto.setPersonalInfoId(entity.getPersonalInfo().getId());
        }

        return dto;
    }

    public static SocialLinks toEntity(
            SocialLinksDTO dto, PersonalInfo personalInfo) {

        if (dto == null) return null;

        SocialLinks entity = new SocialLinks();

        entity.setId(dto.getId());
        entity.setPlatformName(dto.getPlatformName());
        entity.setProfileUrl(dto.getProfileUrl());
        entity.setDisplayOrder(dto.getDisplayOrder());
        entity.setPersonalInfo(personalInfo);

        return entity;
    }
}