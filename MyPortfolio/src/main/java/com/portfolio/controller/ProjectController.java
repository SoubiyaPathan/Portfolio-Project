package com.portfolio.controller;

import com.portfolio.dto.ProjectDTO;
import com.portfolio.entity.Project;
import com.portfolio.service.ProjectsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/project")
@CrossOrigin(originPatterns = {"http://localhost:4200", "https://*.vercel.app", "https://*.onrender.com"})
public class ProjectController {

    @Autowired
    private ProjectsService projectsService;

    @GetMapping
    public List<ProjectDTO> getAllProjects(){
        return projectsService.getAllProjects();
    }

    @GetMapping("/{id}")
    public ProjectDTO getProjectById(Long id){
        return projectsService.getProjectById(id)
                .orElseThrow(() -> new RuntimeException("Project is not found"));

    }

    @PostMapping
    public ProjectDTO saveProjectDetails(@RequestBody ProjectDTO projectDto){
        return projectsService.saveProjectDetails(projectDto);
    }

    @PutMapping("/{id}")
    public ProjectDTO updateProjectDetails(@PathVariable Long id, @RequestBody ProjectDTO updateProjectDto){
        return projectsService.updateProjectDetails(id, updateProjectDto);
    }

    @DeleteMapping
    public String deleteProjectDetails(@PathVariable long id){
        projectsService.deleteProjectDetails(id);

        return "Project deleted Successfully";
    }
}
