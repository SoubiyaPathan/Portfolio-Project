package com.portfolio.repository;

import com.portfolio.entity.PersonalInfo;
import com.portfolio.entity.TechnicalSkills;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TechnicalSkillRepository extends JpaRepository<TechnicalSkills,Long> {
}
