package com.portfolio.repository;

import com.portfolio.entity.Experience;
import com.portfolio.entity.PersonalInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExperienceRepository extends JpaRepository<Experience,Long> {
}
