package com.portfolio.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ProjectTechnologiesDTO {

    private Long id;
    private String technologyName;

    private Long projectId;
}

