package com.portfolio.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class EducationDTO {

    private Long id;
    private String institutionName;
    private String qualification;
    private String specialization;
    private Integer startYear;
    private Integer endYear;
    private String location;
    private BigDecimal score;
    private String scoreType;

    private Long personalInfoId;
}