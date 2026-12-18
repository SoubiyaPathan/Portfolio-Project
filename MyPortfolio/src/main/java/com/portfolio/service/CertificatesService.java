package com.portfolio.service;

import com.portfolio.dto.CertificationDTO;
import com.portfolio.entity.Certifications;

import java.util.List;
import java.util.Optional;

public interface CertificatesService {

    List<CertificationDTO> getAllCertificates();

    Optional<CertificationDTO> getCertificateById(Long id);

    CertificationDTO saveCertificates(CertificationDTO certificatesDto);

    CertificationDTO updateCertificates(Long id, CertificationDTO updateCertificatesDto);

    void deleteCertificates(Long id);
}
