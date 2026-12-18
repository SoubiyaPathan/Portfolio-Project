package com.portfolio.dto;

import com.portfolio.Enum.EmploymentType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ExperienceDTO {

    private Long id;
    private String companyName;
    private String jobTitle;
    private String clientName;
    private EmploymentType employmentType;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isCurrent;
    private String location;

    private Long personalInfoId;
}

