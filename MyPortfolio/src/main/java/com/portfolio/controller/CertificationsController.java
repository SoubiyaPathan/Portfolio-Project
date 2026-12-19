package com.portfolio.controller;

import com.portfolio.dto.CertificationDTO;
import com.portfolio.service.CertificatesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/certifications")
@CrossOrigin(originPatterns = {"http://localhost:4200", "https://*.vercel.app", "https://*.onrender.com"})
public class CertificationsController {

    @Autowired
    private CertificatesService certificatesService;

    @GetMapping
    public ResponseEntity<List<CertificationDTO>> getAllCertificates() {
        return ResponseEntity.ok(
                certificatesService.getAllCertificates());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CertificationDTO> getCertificateById(@PathVariable Long id) {

        return certificatesService.getCertificateById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CertificationDTO> saveCertificates(@RequestBody CertificationDTO dto) {

        return ResponseEntity.ok(certificatesService.saveCertificates(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CertificationDTO> updateCertificates(
            @PathVariable Long id,
            @RequestBody CertificationDTO certificationsDto) {


        return ResponseEntity.ok(certificatesService.updateCertificates(id,certificationsDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCertificates(@PathVariable Long id) {

        certificatesService.deleteCertificates(id);

        return ResponseEntity.noContent().build();
    }
}
