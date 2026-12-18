package com.portfolio.service;

import com.portfolio.dto.ProjectTechnologiesDTO;
import com.portfolio.entity.ProjectTechnology;

import java.util.List;
import java.util.Optional;

public interface ProjectTechnologiesService {

    List<ProjectTechnologiesDTO> getAllProjectTechnologies();

    Optional<ProjectTechnologiesDTO> getProjectTechnologyById(Long id);

    ProjectTechnologiesDTO saveProjectTechnologies(ProjectTechnologiesDTO projectTechnologiesDTO);

    ProjectTechnologiesDTO updateProjectTechnologyDetails(Long id, ProjectTechnologiesDTO updateProjectTechnologiesDto);

    void deleteProjectTechnologyDetails(Long id);
}
