package com.portfolio.mapper;

import com.portfolio.dto.CertificationDTO;
import com.portfolio.entity.Certifications;
import com.portfolio.entity.PersonalInfo;

public class CertificationMapper {

    public static CertificationDTO toDTO(Certifications entity) {

        if (entity == null) return null;

        CertificationDTO dto = new CertificationDTO();

        dto.setId(entity.getId());
        dto.setCertificateName(entity.getCertificateName());
        dto.setIssuingOrganization(entity.getIssuingOrganization());
        dto.setIssueDate(entity.getIssueDate());
        dto.setCertificateUrl(entity.getCertificateUrl());

        if (entity.getPersonalInfo() != null) {
            dto.setPersonalInfoId(entity.getPersonalInfo().getId());
        }

        return dto;
    }

    public static Certifications toEntity(
            CertificationDTO dto, PersonalInfo personalInfo) {

        if (dto == null) return null;

        Certifications entity = new Certifications();

        entity.setId(dto.getId());
        entity.setCertificateName(dto.getCertificateName());
        entity.setIssuingOrganization(dto.getIssuingOrganization());
        entity.setIssueDate(dto.getIssueDate());
        entity.setCertificateUrl(dto.getCertificateUrl());
        entity.setPersonalInfo(personalInfo);

        return entity;
    }
}