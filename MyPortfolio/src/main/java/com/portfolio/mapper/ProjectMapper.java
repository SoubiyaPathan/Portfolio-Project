package com.portfolio.mapper;

import com.portfolio.dto.ProjectDTO;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.entity.Project;

public class ProjectMapper {

    public static ProjectDTO toDTO(Project entity) {

        if (entity == null) return null;

        ProjectDTO dto = new ProjectDTO();

        dto.setId(entity.getId());
        dto.setProjectTitle(entity.getProjectTitle());
        dto.setProjectType(entity.getProjectType());
        dto.setDescription(entity.getDescription());
        dto.setStartDate(entity.getStartDate());
        dto.setEndDate(entity.getEndDate());
        dto.setProjectImage(entity.getProjectImage());
        dto.setGithubUrl(entity.getGithubUrl());
        dto.setLiveUrl(entity.getLiveUrl());
        dto.setDisplayOrder(entity.getDisplayOrder());

        if (entity.getPersonalInfo() != null) {
            dto.setPersonalInfoId(entity.getPersonalInfo().getId());
        }

        return dto;
    }

    public static Project toEntity(
            ProjectDTO dto, PersonalInfo personalInfo) {

        if (dto == null) return null;

        Project entity = new Project();

        entity.setId(dto.getId());
        entity.setProjectTitle(dto.getProjectTitle());
        entity.setProjectType(dto.getProjectType());
        entity.setDescription(dto.getDescription());
        entity.setStartDate(dto.getStartDate());
        entity.setEndDate(dto.getEndDate());
        entity.setProjectImage(dto.getProjectImage());
        entity.setGithubUrl(dto.getGithubUrl());
        entity.setLiveUrl(dto.getLiveUrl());
        entity.setDisplayOrder(dto.getDisplayOrder());
        entity.setPersonalInfo(personalInfo);

        return entity;
    }
}