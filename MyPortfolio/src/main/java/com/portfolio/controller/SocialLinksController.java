package com.portfolio.controller;

import com.portfolio.dto.SocialLinksDTO;
import com.portfolio.entity.SocialLinks;
import com.portfolio.service.SocialLinksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/socialLinks")
@CrossOrigin(originPatterns = {"http://localhost:4200", "https://*.vercel.app", "https://*.onrender.com"})
public class SocialLinksController {

    @Autowired
    private SocialLinksService socialLinksService;

    @GetMapping
    public ResponseEntity<List<SocialLinksDTO>> getAllSocialLinks() {
        return ResponseEntity.ok(
                socialLinksService.getAllSocialLinks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SocialLinksDTO> getSocialLinksById(@PathVariable Long id) {

        return socialLinksService.getSocialLinksById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SocialLinksDTO> saveSocialLinks(@RequestBody SocialLinksDTO socialLinksDTO) {

        return ResponseEntity.ok(socialLinksService.saveSocialLinks(socialLinksDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SocialLinksDTO> updateSocialLinks(
            @PathVariable Long id,
            @RequestBody SocialLinksDTO socialLinksDTO) {

        return ResponseEntity.ok(socialLinksService.updateSocialLinks(id,socialLinksDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSocialLInks(@PathVariable Long id) {

        socialLinksService.deleteSocialLInks(id);

        return ResponseEntity.noContent().build();
    }
}
