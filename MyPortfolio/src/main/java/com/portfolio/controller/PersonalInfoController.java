package com.portfolio.controller;

import com.portfolio.dto.PersonalInfoDTO;
import com.portfolio.service.PersonalInfoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personalInfo")
@CrossOrigin(originPatterns = {"http://localhost:4200", "https://*.vercel.app", "https://*.onrender.com"})
public class PersonalInfoController {


    private final PersonalInfoService personalInfoService;

    public PersonalInfoController(PersonalInfoService personalInfoService) {
        this.personalInfoService = personalInfoService;
    }

    // Get all personal information
    @GetMapping
    public ResponseEntity<List<PersonalInfoDTO>> getAllPersonalInfo() {
        return ResponseEntity.ok(
                personalInfoService.getAllPersonalInfo());

    }

    // Get personal information by ID
    @GetMapping("/{id}")
    public ResponseEntity<PersonalInfoDTO> getPersonalInfoById(
            @PathVariable Long id) {

        return personalInfoService.getPersonalInfoById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Save personal information
    @PostMapping
    public ResponseEntity<PersonalInfoDTO> savePersonalInfo(
            @RequestBody PersonalInfoDTO personalInfoDTO) {

        return ResponseEntity.ok(
                personalInfoService.savePersonalInfo(personalInfoDTO)
        );
    }

    // Update personal information
    @PutMapping("/{id}")
    public ResponseEntity<PersonalInfoDTO> updatePersonalInfo(
            @PathVariable Long id,
            @RequestBody PersonalInfoDTO personalInfoDTO) {

        PersonalInfoDTO updatedInfo =
                personalInfoService.updatePersonalInfo(id, personalInfoDTO);

        return ResponseEntity.ok(updatedInfo);
    }

    // Delete personal information
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePersonalInfo(
            @PathVariable Long id) {

        personalInfoService.deletePersonalInfo(id);

        return ResponseEntity.noContent().build();
    }

}
