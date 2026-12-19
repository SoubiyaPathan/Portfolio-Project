package com.portfolio.controller;

import com.portfolio.dto.ProjectTechnologiesDTO;
import com.portfolio.entity.ProjectTechnology;
import com.portfolio.service.ProjectTechnologiesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/technology")
@CrossOrigin(originPatterns = {"http://localhost:4200", "https://*.vercel.app", "https://*.onrender.com"})
public class ProjectTechnologyController {

    @Autowired
    private ProjectTechnologiesService projectTechnologiesService;

    @GetMapping
    public List<ProjectTechnologiesDTO> getAllProjectTechnologies(){
        return projectTechnologiesService.getAllProjectTechnologies();
    }

    @GetMapping("/{id}")
    public ProjectTechnologiesDTO getProjectTechnologyById(Long id){
        return projectTechnologiesService.getProjectTechnologyById(id)
                .orElseThrow(() -> new RuntimeException("Project Technology is not found"));

    }

    @PostMapping
    public ProjectTechnologiesDTO saveProjectTechnologies(@RequestBody ProjectTechnologiesDTO projectTechnologyDto){
        return projectTechnologiesService.saveProjectTechnologies(projectTechnologyDto);
    }

    @PutMapping("/{id}")
    public ProjectTechnologiesDTO updateProjectDetails(@PathVariable Long id, @RequestBody ProjectTechnologiesDTO updateProjectTechnologyDto){
        return projectTechnologiesService.updateProjectTechnologyDetails(id, updateProjectTechnologyDto);
    }

    @DeleteMapping
    public String deleteProjectTechnologyDetails(@PathVariable long id){
        projectTechnologiesService.deleteProjectTechnologyDetails(id);

        return "Project Technology deleted Successfully";
    }
}
