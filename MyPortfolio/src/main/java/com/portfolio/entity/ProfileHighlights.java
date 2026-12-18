package com.portfolio.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "profile_highlights")
@Getter
@Setter
public class ProfileHighlights {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "personal_info_id")
    private PersonalInfo personalInfo;

    @Column(name = "highlight_title")
    private String highlightTitle;

    private String description;

    private String category;

    @Column(name = "display_order")
    private Integer displayOrder;
}