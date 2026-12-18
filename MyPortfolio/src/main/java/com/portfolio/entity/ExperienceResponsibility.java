package com.portfolio.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "experience_responsibilities")
@Getter
@Setter
public class ExperienceResponsibility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "experience_id")
    private Experience experience;

    @Column(name = "responsibility", nullable = false)
    private String responsibility;

    @Column(name = "display_order")
    private Integer displayOrder;
}
