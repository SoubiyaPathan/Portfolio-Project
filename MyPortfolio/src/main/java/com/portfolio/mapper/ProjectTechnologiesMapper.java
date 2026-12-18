package com.portfolio.mapper;

import com.portfolio.dto.ProjectTechnologiesDTO;
import com.portfolio.entity.Project;
import com.portfolio.entity.ProjectTechnology;

public class ProjectTechnologiesMapper {

    public static ProjectTechnologiesDTO toDTO(
            ProjectTechnology entity) {

        if (entity == null) return null;

        ProjectTechnologiesDTO dto = new ProjectTechnologiesDTO();

        dto.setId(entity.getId());
        dto.setTechnologyName(entity.getTechnologyName());

        if (entity.getProject() != null) {
            dto.setProjectId(entity.getProject().getId());
        }

        return dto;
    }

    public static ProjectTechnology toEntity(
            ProjectTechnologiesDTO dto, Project project) {

        if (dto == null) return null;

        ProjectTechnology entity = new ProjectTechnology();

        entity.setId(dto.getId());
        entity.setTechnologyName(dto.getTechnologyName());
        entity.setProject(project);

        return entity;
    }
}