package com.portfolio.repository;

import com.portfolio.entity.Education;
import com.portfolio.entity.PersonalInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EducationRepository extends JpaRepository<Education,Long> {
}
