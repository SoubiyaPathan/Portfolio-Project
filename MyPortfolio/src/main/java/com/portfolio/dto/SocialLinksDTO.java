package com.portfolio.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class SocialLinksDTO {

    private Long id;
    private String platformName;
    private String profileUrl;
    private Integer displayOrder;

    private Long personalInfoId;
}