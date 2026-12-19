package com.portfolio.controller;


import com.portfolio.dto.SoftSkillsDTO;
import com.portfolio.service.SoftSkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/softSkill")
@CrossOrigin(originPatterns = {"http://localhost:4200", "https://*.vercel.app", "https://*.onrender.com"})
public class SoftSkillController {

    @Autowired
    private SoftSkillService softSkillService;

    @GetMapping
    public ResponseEntity<List<SoftSkillsDTO>> getAllSoftSkills() {
        return ResponseEntity.ok(
                softSkillService.getAllSoftSkills());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SoftSkillsDTO> getSoftSkillsById(
            @PathVariable Long id) {

        return softSkillService.getSoftSkillsById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SoftSkillsDTO> saveSoftSkills(
            @RequestBody SoftSkillsDTO softSkillsDTO) {

        return ResponseEntity.ok(
                softSkillService.saveSoftSkills(softSkillsDTO)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<SoftSkillsDTO> updateSoftSkillDetails(
            @PathVariable Long id,
            @RequestBody SoftSkillsDTO softSkillsDTO) {

        return ResponseEntity.ok(
                softSkillService.updateSoftSkillDetails(id, softSkillsDTO)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSoftSkills(
            @PathVariable Long id) {

        softSkillService.deleteSoftSkills(id);

        return ResponseEntity.noContent().build();
    }

}
