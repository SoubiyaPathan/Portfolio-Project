package com.portfolio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TechnicalSkillDTO {
    private Long id;
    private String skillName;
    private String category;
    private Integer proficiency;
    private Integer displayOrder;

    private Long personalInfoId;
}

