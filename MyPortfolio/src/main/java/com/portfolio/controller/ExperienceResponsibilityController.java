package com.portfolio.controller;

import com.portfolio.dto.ExperienceResponsibilitiesDTO;
import com.portfolio.entity.Experience;
import com.portfolio.entity.ExperienceResponsibility;
import com.portfolio.mapper.ExperienceResponsibilitiesMapper;
import com.portfolio.service.ExperienceResponsibilityService;
import com.portfolio.service.ExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/responsibility")
@CrossOrigin(originPatterns = {"http://localhost:4200", "https://*.vercel.app", "https://*.onrender.com"})
public class ExperienceResponsibilityController {

    @Autowired
    private ExperienceResponsibilityService experienceResponsibilityService;

    @GetMapping
    public ResponseEntity<List<ExperienceResponsibilitiesDTO>> getAllExperience() {
        return ResponseEntity.ok(
                experienceResponsibilityService.getAllResponsibilities());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExperienceResponsibilitiesDTO> getExperienceById(
            @PathVariable Long id) {

        return experienceResponsibilityService.getResponsibilityById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ExperienceResponsibilitiesDTO> saveResponsibility(
            @RequestBody ExperienceResponsibilitiesDTO experienceResponsibilitiesDTO) {

        return ResponseEntity.ok(experienceResponsibilityService.saveResponsibility(experienceResponsibilitiesDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExperienceResponsibilitiesDTO> updateResponsibility(
            @PathVariable Long id,
            @RequestBody ExperienceResponsibilitiesDTO experienceResponsibilitiesDTO) {

        return ResponseEntity.ok(experienceResponsibilityService.updateResponsibility(id,experienceResponsibilitiesDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResponsibility(
            @PathVariable Long id) {

        experienceResponsibilityService.deleteResponsibility(id);

        return ResponseEntity.noContent().build();
    }

}
