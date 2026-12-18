package com.portfolio.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ProfileHighlightsDTO {

    private Long id;
    private String highlightTitle;
    private String description;
    private String category;
    private Integer displayOrder;

    private Long personalInfoId;
}