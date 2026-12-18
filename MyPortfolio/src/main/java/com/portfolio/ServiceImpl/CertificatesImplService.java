package com.portfolio.ServiceImpl;

import com.portfolio.dto.CertificationDTO;
import com.portfolio.entity.Certifications;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.entity.Project;
import com.portfolio.entity.ProjectTechnology;
import com.portfolio.mapper.CertificationMapper;
import com.portfolio.repository.CertificateRepository;
import com.portfolio.repository.PersonalInfoRepository;
import com.portfolio.repository.ProjectRepository;
import com.portfolio.repository.ProjectTechnologyRepository;
import com.portfolio.service.CertificatesService;
import com.portfolio.service.ProjectTechnologiesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CertificatesImplService implements CertificatesService {

    @Autowired
    private CertificateRepository certificateRepository;

    @Autowired
    private PersonalInfoRepository personalInfoRepository;

    @Override
    public List<CertificationDTO> getAllCertificates() {

        return certificateRepository.findAll()
                .stream()
                .map(CertificationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<CertificationDTO> getCertificateById(Long id) {

        return certificateRepository.findById(id)
                .map(CertificationMapper::toDTO);
    }

    @Override
    public CertificationDTO saveCertificates(CertificationDTO dto) {

        if (dto.getPersonalInfoId() == null) {
            throw new IllegalArgumentException(
                    "Personal information ID is required");
        }

        PersonalInfo personalInfo = personalInfoRepository
                .findById(dto.getPersonalInfoId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Personal information not found"));

        Certifications certification = CertificationMapper.toEntity(dto, personalInfo);

        Certifications saved = certificateRepository.save(certification);

        return CertificationMapper.toDTO(saved);
    }

    @Override
    public CertificationDTO updateCertificates(Long id, CertificationDTO dto) {

        Certifications existing = certificateRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Certification not found"));

        existing.setCertificateName(dto.getCertificateName());
        existing.setIssuingOrganization(dto.getIssuingOrganization());
        existing.setIssueDate(dto.getIssueDate());
        existing.setCertificateUrl(dto.getCertificateUrl());

        if (dto.getPersonalInfoId() != null) {

            PersonalInfo personalInfo = personalInfoRepository
                    .findById(dto.getPersonalInfoId())
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Personal information not found"));

            existing.setPersonalInfo(personalInfo);
        }

        Certifications updated = certificateRepository.save(existing);

        return CertificationMapper.toDTO(updated);
    }

    @Override
    public void deleteCertificates(Long id) {

        if (!certificateRepository.existsById(id)) {
            throw new RuntimeException("Certification not found");
        }

        certificateRepository.deleteById(id);
    }
}
