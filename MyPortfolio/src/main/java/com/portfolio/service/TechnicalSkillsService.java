package com.portfolio.service;


import com.portfolio.dto.TechnicalSkillDTO;
import com.portfolio.entity.Education;
import com.portfolio.entity.TechnicalSkills;

import java.util.List;
import java.util.Optional;

public interface TechnicalSkillsService {


    List<TechnicalSkillDTO> getAllTechnicalSkills();

    // Get TechnicalSkills  by ID
    Optional<TechnicalSkillDTO> getTechnicalSkillById(Long id);

    // Save TechnicalSkills information
    TechnicalSkillDTO saveTechnicalSkillInfo(TechnicalSkillDTO technicalSkillDTO);

    // Update TechnicalSkills information
    TechnicalSkillDTO updateTechnicalSkill(Long id, TechnicalSkillDTO technicalSkillDTO);

    // Delete TechnicalSkills information
    void deleteTechnicalSkill(Long id);
}
