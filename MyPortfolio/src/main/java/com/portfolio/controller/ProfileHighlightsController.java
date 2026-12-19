package com.portfolio.controller;

import com.portfolio.dto.ProfileHighlightsDTO;
import com.portfolio.entity.Certifications;
import com.portfolio.entity.ProfileHighlights;
import com.portfolio.service.CertificatesService;
import com.portfolio.service.ProfileHighlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profileHighlights")
@CrossOrigin(originPatterns = {"http://localhost:4200", "https://*.vercel.app", "https://*.onrender.com"})
public class ProfileHighlightsController {

    @Autowired
    private ProfileHighlightService profileHighlightService;

    @GetMapping
    public ResponseEntity<List<ProfileHighlightsDTO>> getAllProfileHighlights() {
        return ResponseEntity.ok(
                profileHighlightService.getAllProfileHighlights());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfileHighlightsDTO> getProfileHighlightsById(@PathVariable Long id) {

        return profileHighlightService.getProfileHighlightsById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ProfileHighlightsDTO> saveProfileHighlights(@RequestBody ProfileHighlightsDTO profileHighlightsDTO) {

        return ResponseEntity.ok(profileHighlightService.saveProfileHighlights(profileHighlightsDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfileHighlightsDTO> updateProfileHighlights(
            @PathVariable Long id,
            @RequestBody ProfileHighlightsDTO profileHighlightsDTO) {

        return ResponseEntity.ok(profileHighlightService.updateProfileHighlights(id,profileHighlightsDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfileHighlights(@PathVariable Long id) {

        profileHighlightService.deleteProfileHighlights(id);

        return ResponseEntity.noContent().build();
    }
}
