package com.portfolio.repository;

import com.portfolio.entity.PersonalInfo;
import com.portfolio.entity.SoftSkills;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SoftSkillRepository extends JpaRepository<SoftSkills,Long> {
}
