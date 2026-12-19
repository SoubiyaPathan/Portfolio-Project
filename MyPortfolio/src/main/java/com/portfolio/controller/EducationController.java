package com.portfolio.controller;

import com.portfolio.dto.EducationDTO;
import com.portfolio.entity.Education;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.service.EducationService;
import com.portfolio.service.PersonalInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/education")
@CrossOrigin(originPatterns = {"http://localhost:4200", "https://*.vercel.app", "https://*.onrender.com"})
public class EducationController {

    @Autowired
    private EducationService educationService;


    // Get all Education information
    @GetMapping
    public ResponseEntity<List<EducationDTO>> getAllEducation() {
        return ResponseEntity.ok(
                educationService.getAllEducation());
    }

    // Get Education information by ID
    @GetMapping("/{id}")
    public ResponseEntity<EducationDTO> getEducationById(
            @PathVariable Long id) {

        return educationService.getEducationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Save personal information
    @PostMapping
    public ResponseEntity<EducationDTO> saveEducationDetails(
            @RequestBody EducationDTO educationDTO) {

        EducationDTO savedInfo =
                educationService.saveEducationDetails(educationDTO);

        return ResponseEntity.ok(savedInfo);
    }

    // Update Education information
    @PutMapping("/{id}")
    public ResponseEntity<EducationDTO> updateEducationDetails(
            @PathVariable Long id,
            @RequestBody EducationDTO educationDTO) {

        EducationDTO updatedInfo =
                educationService.updateEducationDetails(id, educationDTO);

        return ResponseEntity.ok(updatedInfo);
    }

    // Delete Education information
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEducationDetails(
            @PathVariable Long id) {

        educationService.deleteEducationDetails(id);

        return ResponseEntity.noContent().build();
    }

}
