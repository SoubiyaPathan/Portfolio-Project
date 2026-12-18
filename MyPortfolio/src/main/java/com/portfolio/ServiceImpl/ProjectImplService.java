package com.portfolio.ServiceImpl;

import com.portfolio.dto.ProjectDTO;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.entity.Project;
import com.portfolio.mapper.ProjectMapper;
import com.portfolio.repository.PersonalInfoRepository;
import com.portfolio.repository.ProjectRepository;
import com.portfolio.service.ProjectsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProjectImplService implements ProjectsService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private PersonalInfoRepository personalInfoRepository;

    @Override
    public List<ProjectDTO> getAllProjects() {
        return projectRepository.findAll()
                .stream()
                .map(ProjectMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ProjectDTO> getProjectById(Long id) {
        return projectRepository.findById(id)
                .map(ProjectMapper::toDTO);
    }

    @Override
    public ProjectDTO saveProjectDetails(ProjectDTO projectDto) {

        if(projectDto.getPersonalInfoId() == null){
            throw new IllegalArgumentException("Personal information ID is required");
        }

        PersonalInfo personalInfo = personalInfoRepository.findById(projectDto.getPersonalInfoId())
                .orElseThrow(() -> new RuntimeException("Personal Information is not found"));

        Project project = ProjectMapper.toEntity(projectDto,personalInfo);

        Project savedProject = projectRepository.save(project);

        return ProjectMapper.toDTO(savedProject);

    }

    @Override
    public ProjectDTO updateProjectDetails(Long id, ProjectDTO updateProjectDto) {

        Project existingProject = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project Details not found"));

        existingProject.setProjectTitle(updateProjectDto.getProjectTitle());
        existingProject.setProjectType(updateProjectDto.getProjectType());
        existingProject.setDescription(updateProjectDto.getDescription());
        existingProject.setStartDate(updateProjectDto.getStartDate());
        existingProject.setEndDate(updateProjectDto.getEndDate());
        existingProject.setProjectImage(updateProjectDto.getProjectImage());
        existingProject.setGithubUrl(updateProjectDto.getGithubUrl());
        existingProject.setLiveUrl(updateProjectDto.getLiveUrl());
        existingProject.setDisplayOrder(updateProjectDto.getDisplayOrder());

        if(updateProjectDto.getPersonalInfoId() != null){
            PersonalInfo personalInfo = personalInfoRepository.findById(updateProjectDto.getPersonalInfoId())
                    .orElseThrow(()-> new RuntimeException("Personal Information not found"));

            existingProject.setPersonalInfo(personalInfo);
        }

        Project updatedProject = projectRepository.save(existingProject);


        return ProjectMapper.toDTO(updatedProject);
    }

    @Override
    public void deleteProjectDetails(Long id) {
        if(!projectRepository.existsById(id)){
            throw new RuntimeException("Project not found");
        }
        projectRepository.deleteById(id);
    }
}
