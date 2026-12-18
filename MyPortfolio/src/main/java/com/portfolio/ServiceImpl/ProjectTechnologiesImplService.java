package com.portfolio.ServiceImpl;

import com.portfolio.dto.ProjectTechnologiesDTO;
import com.portfolio.entity.Project;
import com.portfolio.entity.ProjectTechnology;
import com.portfolio.mapper.ProjectTechnologiesMapper;
import com.portfolio.repository.ProjectRepository;
import com.portfolio.repository.ProjectTechnologyRepository;
import com.portfolio.service.ProjectTechnologiesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProjectTechnologiesImplService implements ProjectTechnologiesService {

    @Autowired
    private ProjectTechnologyRepository projectTechnologyRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Override
    public List<ProjectTechnologiesDTO> getAllProjectTechnologies() {
        return projectTechnologyRepository.findAll()
                .stream()
                .map(ProjectTechnologiesMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ProjectTechnologiesDTO> getProjectTechnologyById(Long id) {
        return projectTechnologyRepository.findById(id)
                .map(ProjectTechnologiesMapper::toDTO);
    }

    @Override
    public ProjectTechnologiesDTO saveProjectTechnologies(ProjectTechnologiesDTO projectTechnologyDto ) {

        if(projectTechnologyDto.getProjectId() == null){
            throw new IllegalArgumentException("Project ID is required");
        }

        Project project = projectRepository.findById(projectTechnologyDto.getProjectId())
                .orElseThrow(() ->
                        new RuntimeException("Project not found"));

        ProjectTechnology projectTechnology = ProjectTechnologiesMapper.toEntity(projectTechnologyDto,project);

        ProjectTechnology savedTechnology = projectTechnologyRepository.save(projectTechnology);

        return ProjectTechnologiesMapper.toDTO(savedTechnology);

    }

    @Override
    public ProjectTechnologiesDTO updateProjectTechnologyDetails(Long id, ProjectTechnologiesDTO updateProjectTechnologiesDto) {

        ProjectTechnology existingTechnology = projectTechnologyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project Technology Details not found"));

        existingTechnology.setTechnologyName(updateProjectTechnologiesDto.getTechnologyName());

        if(updateProjectTechnologiesDto.getProjectId() != null){
            Project project = projectRepository.findById(updateProjectTechnologiesDto.getProjectId())
                    .orElseThrow(() -> new RuntimeException("Project not found"));
            existingTechnology.setProject(project);
        }

        ProjectTechnology updatedprojectTechnology = projectTechnologyRepository.save(existingTechnology);
        return ProjectTechnologiesMapper.toDTO(updatedprojectTechnology);
    }

    @Override
    public void deleteProjectTechnologyDetails(Long id) {
        if(!projectTechnologyRepository.existsById(id)){
            throw new RuntimeException("Project Technology not found");
        }
        projectTechnologyRepository.deleteById(id);
    }


}
