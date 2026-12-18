package com.portfolio.service;

import com.portfolio.dto.ProjectDTO;
import com.portfolio.entity.Project;

import java.util.List;
import java.util.Optional;

public interface ProjectsService {

    List<ProjectDTO> getAllProjects();

    Optional<ProjectDTO> getProjectById(Long id);

    ProjectDTO saveProjectDetails(ProjectDTO projectDto);

    ProjectDTO updateProjectDetails(Long id, ProjectDTO updateProjectDto);

    void deleteProjectDetails(Long id);
}
