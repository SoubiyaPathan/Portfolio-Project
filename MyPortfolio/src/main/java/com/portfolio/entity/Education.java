package com.portfolio.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "education")
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "personal_info_id")
    private PersonalInfo personalInfo;

    @Column(name = "institution_name")
    private String institutionName;

    private String qualification;

    private String specialization;

    @Column(name = "start_year")
    private Integer startYear;

    @Column(name = "end_year")
    private Integer endYear;

    private String location;

    @Column(name = "score", precision = 4, scale = 2)
    private BigDecimal score;

    @Column(name = "score_type")
    private String scoreType;

}
