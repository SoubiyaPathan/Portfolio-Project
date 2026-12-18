package com.portfolio.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "technical_skills")
@Getter
@Setter
public class TechnicalSkills {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "personal_info_id")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private PersonalInfo personalInfo;

    @Column(name = "skill_name", nullable = false)
    private String skillName;

    private String category;

    private Integer proficiency;

    @Column(name = "display_order")
    private Integer displayOrder;
}
