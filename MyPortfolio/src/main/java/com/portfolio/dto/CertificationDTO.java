package com.portfolio.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class CertificationDTO {

    private Long id;
    private String certificateName;
    private String issuingOrganization;
    private LocalDate issueDate;
    private String certificateUrl;

    private Long personalInfoId;
}