package com.portfolio.controller;

import com.portfolio.dto.ExperienceDTO;
import com.portfolio.entity.Experience;
import com.portfolio.mapper.ExperienceMapper;
import com.portfolio.service.ExperienceService;
import com.portfolio.service.PersonalInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/experience")
@CrossOrigin(originPatterns = {"http://localhost:4200", "https://*.vercel.app", "https://*.onrender.com"})
public class ExperienceController {

    @Autowired
    private ExperienceService experienceService;

    @Autowired
    private PersonalInfoService personalInfoService;

    @GetMapping
    public ResponseEntity<List<ExperienceDTO>> getAllExperience() {
        return ResponseEntity.ok(
                experienceService.getAllExperience());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExperienceDTO> getExperienceById(
            @PathVariable Long id) {

        return experienceService.getExperienceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ExperienceDTO> saveExperienceDetails(
            @RequestBody ExperienceDTO experienceDTO) {


        return ResponseEntity.ok(experienceService.saveExperienceDetails(experienceDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExperienceDTO> updateExperienceDetails(
            @PathVariable Long id,
            @RequestBody ExperienceDTO experienceDTO) {

        return ResponseEntity.ok(experienceService.updaExperienceDTOteExperienceDetails(id,experienceDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExperienceDetails(
            @PathVariable Long id) {

        experienceService.deleteExperienceDetails(id);

        return ResponseEntity.noContent().build();
    }

}
