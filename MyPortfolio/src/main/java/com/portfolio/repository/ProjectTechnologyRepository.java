package com.portfolio.repository;

import com.portfolio.entity.Experience;
import com.portfolio.entity.ProjectTechnology;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectTechnologyRepository extends JpaRepository<ProjectTechnology,Long> {
}
