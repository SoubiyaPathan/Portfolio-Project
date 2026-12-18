package com.portfolio.dto;

import com.portfolio.Enum.EmploymentType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ProjectDTO {

    private Long id;
    private String projectTitle;
    private String projectType;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String projectImage;
    private String githubUrl;
    private String liveUrl;
    private Integer displayOrder;

    private Long personalInfoId;
    private String backend_github_url;
}

