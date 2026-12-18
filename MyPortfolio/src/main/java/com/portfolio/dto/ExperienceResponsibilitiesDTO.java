package com.portfolio.dto;

import com.portfolio.Enum.EmploymentType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ExperienceResponsibilitiesDTO {

    private Long id;
    private String responsibility;
    private Integer displayOrder;

    private Long experienceId;
}

