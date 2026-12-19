package com.portfolio.controller;

import com.portfolio.dto.TechnicalSkillDTO;
import com.portfolio.entity.TechnicalSkills;
import com.portfolio.service.TechnicalSkillsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/technicalSkills")
@CrossOrigin(originPatterns = {"http://localhost:4200", "https://*.vercel.app", "https://*.onrender.com"})
public class TechnicalSkillsController {
    
    @Autowired
    private TechnicalSkillsService technicalSkillsService;
    

    // Get all Technical information
    @GetMapping
    public ResponseEntity<List<TechnicalSkillDTO>> getAllTechnicalSkills() {
        return ResponseEntity.ok(
                technicalSkillsService.getAllTechnicalSkills());
    }

    // Get Technical information by ID
    @GetMapping("/{id}")
    public ResponseEntity<TechnicalSkillDTO> getTechnicalSkillById(
            @PathVariable Long id) {

        return technicalSkillsService.getTechnicalSkillById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Save Technical information
    @PostMapping
    public ResponseEntity<TechnicalSkillDTO> saveTechnicalSkillInfo(
            @RequestBody TechnicalSkillDTO technicalSkillDTO) {

        TechnicalSkillDTO savedInfo =
                technicalSkillsService.saveTechnicalSkillInfo(technicalSkillDTO);

        return ResponseEntity.ok(savedInfo);
    }

    // Update Technical information
    @PutMapping("/{id}")
    public ResponseEntity<TechnicalSkillDTO> updateTechnicalSkill(
            @PathVariable Long id,
            @RequestBody TechnicalSkillDTO technicalSkillDTO) {

        TechnicalSkillDTO updatedSkills =
                technicalSkillsService.updateTechnicalSkill(id, technicalSkillDTO);

        return ResponseEntity.ok(updatedSkills);
    }

    // Delete Technical information
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTechnicalSkill(
            @PathVariable Long id) {

        technicalSkillsService.deleteTechnicalSkill(id);

        return ResponseEntity.noContent().build();
    }

}
