package com.portfolio.service;


import com.portfolio.dto.ExperienceResponsibilitiesDTO;
import com.portfolio.entity.ExperienceResponsibility;

import java.util.List;
import java.util.Optional;

public interface ExperienceResponsibilityService {

    List<ExperienceResponsibilitiesDTO> getAllResponsibilities();

    Optional<ExperienceResponsibilitiesDTO> getResponsibilityById(Long id);

    ExperienceResponsibilitiesDTO saveResponsibility(
            ExperienceResponsibilitiesDTO experienceResponsibilitiesDTO);

    ExperienceResponsibilitiesDTO updateResponsibility(
            Long id, ExperienceResponsibilitiesDTO experienceResponsibilitiesDTO);

    void deleteResponsibility(Long id);
}
